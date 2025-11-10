package com.hms.appointmentService.controller;

import com.hms.appointmentService.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

import com.hms.appointmentService.model.Appointment;
import com.hms.appointmentService.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/v1/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    // ✅ Create new appointment
    @PostMapping
    public ResponseEntity<?> book(@RequestBody Appointment appointment) {
        try {
            Appointment saved = service.bookAppointment(appointment);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (DuplicateKeyException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Slot already taken for this doctor");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    // ✅ Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        Optional<Appointment> appt = service.getById(id);
        return appt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // ✅ Cancel appointment
    @PostMapping("/{id}/cancel")
    public ResponseEntity<?> cancel(@PathVariable Long id) {
        try {
            service.cancelAppointment(id);
            return ResponseEntity.ok("Appointment cancelled successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    // ✅ Complete appointment
    @PostMapping("/{id}/complete")
    public ResponseEntity<?> complete(@PathVariable Long id) {
        try {
            service.completeAppointment(id);
            return ResponseEntity.ok("Appointment marked as completed");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    // 🆕 ✅ Reschedule Appointment
    @PostMapping("/{id}/reschedule")
    public ResponseEntity<?> reschedule(@PathVariable Long id, @RequestBody Map<String, String> body) {
        try {
            LocalDateTime newStart = LocalDateTime.parse(body.get("slotStart"));
            LocalDateTime newEnd = LocalDateTime.parse(body.get("slotEnd"));
            Appointment updated = service.rescheduleAppointment(id, newStart, newEnd);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    // 🆕 ✅ Mark No-Show
    @PostMapping("/{id}/noshow")
    public ResponseEntity<?> noShow(@PathVariable Long id) {
        try {
            service.markNoShow(id);
            return ResponseEntity.ok("Appointment marked as no-show");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}

