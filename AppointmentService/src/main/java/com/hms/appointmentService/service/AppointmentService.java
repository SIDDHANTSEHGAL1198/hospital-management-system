package com.hms.appointmentService.service;

import com.hms.appointmentService.model.Appointment;
import com.hms.appointmentService.repository.AppointmentRepository;
import com.hms.appointmentService.dto.DoctorDto;
import com.hms.appointmentService.dto.PatientDto;
import com.hms.appointmentService.dto.NotificationDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repo;

    @Autowired
    private RestTemplate restTemplate;

    private static final String PATIENT_SERVICE_URL = "http://localhost:8081/patients/";
    private static final String DOCTOR_SERVICE_URL = "http://localhost:8082/doctors/";
    private static final String BILLING_SERVICE_URL = "http://localhost:8083/bills/";
    private static final String NOTIFICATION_SERVICE_URL = "http://localhost:8086/notifications/";

    // ============================
    // (a) BOOK APPOINTMENT
    // ============================
    public Appointment bookAppointment(Appointment appointment) {
        // Validate Patient
        PatientDto patient = restTemplate.getForObject(PATIENT_SERVICE_URL + appointment.getPatientId(), PatientDto.class);
        if (patient == null || !patient.isActive()) {
            throw new IllegalArgumentException("Patient not found or inactive");
        }

        // Validate Doctor
        DoctorDto doctor = restTemplate.getForObject(DOCTOR_SERVICE_URL + appointment.getDoctorId(), DoctorDto.class);
        if (doctor == null || !doctor.isActive()) {
            throw new IllegalArgumentException("Doctor not found or inactive");
        }

        // Validate department match
        if (!doctor.getDepartment().equalsIgnoreCase(appointment.getDepartment())) {
            throw new IllegalArgumentException("Doctor department mismatch");
        }

        // Slot validity: must be ≥ 2 hours in future
        if (Duration.between(LocalDateTime.now(), appointment.getSlotStart()).toHours() < 2) {
            throw new IllegalArgumentException("Slot must be at least 2 hours in the future");
        }

        // Check overlapping slots
        List<Appointment> all = repo.findAll();
        boolean conflict = all.stream().anyMatch(a ->
                a.getDoctorId().equals(appointment.getDoctorId()) &&
                        a.getSlotStart().isBefore(appointment.getSlotEnd()) &&
                        a.getSlotEnd().isAfter(appointment.getSlotStart()) &&
                        !"CANCELLED".equalsIgnoreCase(a.getStatus())
        );

        if (conflict) throw new IllegalArgumentException("Doctor already has an appointment in this slot");

        // Save appointment
        appointment.setStatus("SCHEDULED");
        appointment.setCreatedAt(LocalDateTime.now());
        appointment.setRescheduleCount(0);
        repo.save(appointment);

        // Notify
        NotificationDto notification = new NotificationDto("Appointment confirmed for patient " + patient.getName(), patient.getEmail());
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, notification, Void.class);

        return appointment;
    }

    // ============================
    // (b) RESCHEDULE
    // ============================
    public Appointment rescheduleAppointment(Long id, LocalDateTime newSlotStart, LocalDateTime newSlotEnd) {
        Appointment appt = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        // Max reschedules = 2
        if (appt.getRescheduleCount() != null && appt.getRescheduleCount() >= 2) {
            throw new IllegalStateException("Maximum reschedules reached");
        }

        // Cannot reschedule within 1 hour of slot start
        if (Duration.between(LocalDateTime.now(), appt.getSlotStart()).toMinutes() < 60) {
            throw new IllegalStateException("Cannot reschedule within 1 hour of slot start");
        }

        // Check doctor availability again
        DoctorDto doctor = restTemplate.getForObject(DOCTOR_SERVICE_URL + appt.getDoctorId(), DoctorDto.class);
        if (doctor == null || !doctor.isActive()) throw new IllegalArgumentException("Doctor inactive or missing");

        // Check overlap for the doctor
        List<Appointment> all = repo.findAll();
        boolean overlap = all.stream().anyMatch(a ->
                !a.getAppointmentId().equals(appt.getAppointmentId()) &&
                        a.getDoctorId().equals(appt.getDoctorId()) &&
                        a.getSlotStart().isBefore(newSlotEnd) &&
                        a.getSlotEnd().isAfter(newSlotStart) &&
                        !"CANCELLED".equalsIgnoreCase(a.getStatus())
        );
        if (overlap) throw new IllegalArgumentException("Doctor unavailable in new slot");

        appt.setSlotStart(newSlotStart);
        appt.setSlotEnd(newSlotEnd);
        appt.setStatus("SCHEDULED");
        appt.setRescheduleCount((appt.getRescheduleCount() == null ? 1 : appt.getRescheduleCount() + 1));

        repo.updateStatus(appt.getAppointmentId(), appt.getStatus());

        // Notify
        NotificationDto notification = new NotificationDto("Appointment rescheduled", doctor.getEmail());
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, notification, Void.class);

        return appt;
    }

    // ============================
    // (c) CANCEL APPOINTMENT
    // ============================
    public void cancelAppointment(Long id) {
        Appointment appt = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Appointment not found"));

        if ("CANCELLED".equalsIgnoreCase(appt.getStatus()))
            throw new IllegalStateException("Already cancelled");

        repo.updateStatus(id, "CANCELLED");

        // Determine refund policy
        long hoursBefore = Duration.between(LocalDateTime.now(), appt.getSlotStart()).toHours();
        double refundPercent = (hoursBefore > 2) ? 1.0 : 0.5;

        // Notify Billing
        restTemplate.postForObject(BILLING_SERVICE_URL + "applyCancellation/" + id + "?refund=" + refundPercent, null, Void.class);

        // Notify patient
        NotificationDto notification = new NotificationDto("Appointment cancelled. Refund: " + (refundPercent * 100) + "%", "system@hms.com");
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, notification, Void.class);
    }

    // ============================
    // (d) MARK NO-SHOW
    // ============================
    public void markNoShow(Long id) {
        Appointment appt = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        repo.updateStatus(id, "NO_SHOW");

        // Notify billing service
        restTemplate.postForObject(BILLING_SERVICE_URL + "noshow/" + id, null, Void.class);

        // Optional notification
        NotificationDto notification = new NotificationDto("Patient marked as no-show for appointment " + id, "reception@hms.com");
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, notification, Void.class);
    }

    // ============================
    // (e) COMPLETE APPOINTMENT
    // ============================
    public void completeAppointment(Long id) {
        Appointment appt = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Appointment not found"));
        repo.updateStatus(id, "COMPLETED");

        // Trigger Billing
        restTemplate.postForObject(BILLING_SERVICE_URL + "generate/" + id, null, Void.class);

        // Notify
        NotificationDto notification = new NotificationDto("Appointment completed successfully", "system@hms.com");
        restTemplate.postForObject(NOTIFICATION_SERVICE_URL, notification, Void.class);
    }

    // ============================
    // GET BY ID
    // ============================
    public Optional<Appointment> getById(Long id) {
        return repo.findById(id);
    }
}
