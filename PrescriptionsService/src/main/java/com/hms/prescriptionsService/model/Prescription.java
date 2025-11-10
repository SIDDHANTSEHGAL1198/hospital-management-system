package com.hms.prescriptionsService.model;

import java.sql.Timestamp;

public class Prescription {
    private Long prescriptionId;
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private String medication;
    private String dosage;
    private Integer days;
    private Timestamp issuedAt;

    private Prescription(Builder builder) {
        this.prescriptionId = builder.prescriptionId;
        this.appointmentId = builder.appointmentId;
        this.patientId = builder.patientId;
        this.doctorId = builder.doctorId;
        this.medication = builder.medication;
        this.dosage = builder.dosage;
        this.days = builder.days;
        this.issuedAt = builder.issuedAt;
    }

    public static class Builder {
        private Long prescriptionId;
        private Long appointmentId;
        private Long patientId;
        private Long doctorId;
        private String medication;
        private String dosage;
        private Integer days;
        private Timestamp issuedAt;

        public Builder prescriptionId(Long prescriptionId) { this.prescriptionId = prescriptionId; return this; }
        public Builder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }
        public Builder patientId(Long patientId) { this.patientId = patientId; return this; }
        public Builder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public Builder medication(String medication) { this.medication = medication; return this; }
        public Builder dosage(String dosage) { this.dosage = dosage; return this; }
        public Builder days(Integer days) { this.days = days; return this; }
        public Builder issuedAt(Timestamp issuedAt) { this.issuedAt = issuedAt; return this; }

        public Prescription build() { return new Prescription(this); }
    }

    // Getters
    public Long getPrescriptionId() { return prescriptionId; }
    public Long getAppointmentId() { return appointmentId; }
    public Long getPatientId() { return patientId; }
    public Long getDoctorId() { return doctorId; }
    public String getMedication() { return medication; }
    public String getDosage() { return dosage; }
    public Integer getDays() { return days; }
    public Timestamp getIssuedAt() { return issuedAt; }
}

