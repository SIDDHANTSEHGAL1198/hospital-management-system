package com.hms.prescriptionsService.controller;


import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hms.prescriptionsService.model.Prescription;
import com.hms.prescriptionsService.service.PrescriptionService;

@RestController
@RequestMapping("/v1/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping
    public Prescription createPrescription(@RequestBody Prescription prescription) {
        return prescriptionService.createPrescription(prescription);
    }

    @GetMapping
    public List<Prescription> getAllPrescriptions() {
        return prescriptionService.getAllPrescriptions();
    }

    @GetMapping("/{id}")
    public Prescription getPrescriptionById(@PathVariable Long id) {
        return prescriptionService.getPrescriptionById(id);
    }

    @GetMapping("/appointment/{appointmentId}")
    public List<Prescription> getByAppointmentId(@PathVariable Long appointmentId) {
        return prescriptionService.getPrescriptionsByAppointment(appointmentId);
    }
}
