package com.hms.billingService.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Bill {
    private Long billId;
    private Long patientId;
    private Long appointmentId;
    private BigDecimal amount;
    private String status;
    private Timestamp createdAt;

    private Bill(Builder builder) {
        this.billId = builder.billId;
        this.patientId = builder.patientId;
        this.appointmentId = builder.appointmentId;
        this.amount = builder.amount;
        this.status = builder.status;
        this.createdAt = builder.createdAt;
    }

    public static class Builder {
        private Long billId;
        private Long patientId;
        private Long appointmentId;
        private BigDecimal amount;
        private String status;
        private Timestamp createdAt;

        public Builder billId(Long billId) { this.billId = billId; return this; }
        public Builder patientId(Long patientId) { this.patientId = patientId; return this; }
        public Builder appointmentId(Long appointmentId) { this.appointmentId = appointmentId; return this; }
        public Builder amount(BigDecimal amount) { this.amount = amount; return this; }
        public Builder status(String status) { this.status = status; return this; }
        public Builder createdAt(Timestamp createdAt) { this.createdAt = createdAt; return this; }

        public Bill build() { return new Bill(this); }
    }

    // Getters
    public Long getBillId() { return billId; }
    public Long getPatientId() { return patientId; }
    public Long getAppointmentId() { return appointmentId; }
    public BigDecimal getAmount() { return amount; }
    public String getStatus() { return status; }
    public Timestamp getCreatedAt() { return createdAt; }
}
