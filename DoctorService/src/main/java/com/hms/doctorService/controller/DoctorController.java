package com.hms.doctorService.controller;

import com.hms.doctorService.model.Doctor;
import com.hms.doctorService.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository repo;

    @GetMapping
    public List<Doctor> getAll(@RequestParam(required = false) String department,
                               @RequestParam(required = false) String specialization) {
        if (department != null)
            return repo.findByDepartment(department);
        else if (specialization != null)
            return repo.findBySpecialization(specialization);
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Doctor> getById(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Doctor doctor) {
        int rows = repo.save(doctor);
        return rows > 0 ?
                ResponseEntity.status(HttpStatus.CREATED).body("Doctor created successfully") :
                ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error creating doctor");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        int rows = repo.delete(id);
        return rows > 0 ?
                ResponseEntity.ok("Doctor deleted successfully") :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor not found");
    }
}
