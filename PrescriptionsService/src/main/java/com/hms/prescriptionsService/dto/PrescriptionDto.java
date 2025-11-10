package com.hms.prescriptionsService.dto;

import java.time.LocalDateTime;

import java.time.LocalDateTime;

public class PrescriptionDto {
    private Long prescriptionId;
    private Long appointmentId;
    private Long patientId;
    private Long doctorId;
    private String medication;
    private String dosage;
    private int days;
    private LocalDateTime issuedAt;

    public PrescriptionDto() {}

    // Getters and Setters
}


