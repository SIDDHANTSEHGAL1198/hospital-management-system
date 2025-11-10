package com.hms.appointmentService.model;

import java.time.LocalDateTime;

public class Appointment {

    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private String department;
    private LocalDateTime slotStart;
    private LocalDateTime slotEnd;
    private String status;
    private LocalDateTime createdAt;
    private Integer rescheduleCount; // ✅ new field

    // Default constructor for Jackson
    public Appointment() {}

    private Appointment(Builder builder) {
        this.appointmentId = builder.appointmentId;
        this.patientId = builder.patientId;
        this.doctorId = builder.doctorId;
        this.department = builder.department;
        this.slotStart = builder.slotStart;
        this.slotEnd = builder.slotEnd;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
        this.rescheduleCount = builder.rescheduleCount;
    }

    // Getters
    public Long getAppointmentId() { return appointmentId; }
    public Long getPatientId() { return patientId; }
    public Long getDoctorId() { return doctorId; }
    public String getDepartment() { return department; }
    public LocalDateTime getSlotStart() { return slotStart; }
    public LocalDateTime getSlotEnd() { return slotEnd; }
    public String getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public Integer getRescheduleCount() { return rescheduleCount; }

    // Setters
    public void setAppointmentId(Long appointmentId) { this.appointmentId = appointmentId; }
    public void setPatientId(Long patientId) { this.patientId = patientId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }
    public void setDepartment(String department) { this.department = department; }
    public void setSlotStart(LocalDateTime slotStart) { this.slotStart = slotStart; }
    public void setSlotEnd(LocalDateTime slotEnd) { this.slotEnd = slotEnd; }
    public void setStatus(String status) { this.status = status; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public void setRescheduleCount(Integer rescheduleCount) { this.rescheduleCount = rescheduleCount; }

    // Builder pattern
    public static class Builder {
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private String department;
        private LocalDateTime slotStart;
        private LocalDateTime slotEnd;
        private String status;
        private LocalDateTime createdAt;
        private Integer rescheduleCount;

        public Builder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }
        public Builder patientId(Long patientId) { this.patientId = patientId; return this; }
        public Builder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder slotStart(LocalDateTime slotStart) { this.slotStart = slotStart; return this; }
        public Builder slotEnd(LocalDateTime slotEnd) { this.slotEnd = slotEnd; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder rescheduleCount(Integer rescheduleCount) { this.rescheduleCount = rescheduleCount; return this; }

        public Appointment build() { return new Appointment(this); }
    }

    @Override
    public String toString() {
        return "Appointment{" +
                "appointmentId=" + appointmentId +
                ", patientId=" + patientId +
                ", doctorId=" + doctorId +
                ", department='" + department + '\'' +
                ", slotStart=" + slotStart +
                ", slotEnd=" + slotEnd +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                ", rescheduleCount=" + rescheduleCount +
                '}';
    }
}
