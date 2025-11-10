package com.hms.patientService.controller;

import com.hms.patientService.model.Patient;
import com.hms.patientService.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/patients")
public class PatientController {

    @Autowired
    private PatientRepository repo;

    @GetMapping
    public List<Patient> getAll(@RequestParam(required = false) String name) {
        if (name != null) return repo.findByName(name);
        return repo.findAll();
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Patient patient) {
        int rows = repo.save(patient);
        if (rows > 0) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Patient created successfully");
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Failed to create patient");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}

