package com.health.appointment.controller;

import com.health.appointment.entity.Appointment;
import com.health.appointment.service.AppointmentService;
import jakarta.validation.Valid; // 👈 This is the missing import!
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    // ✅ Get all appointments
    @GetMapping
    public ResponseEntity<List<Appointment>> getAll() {
        return ResponseEntity.ok(service.getAllAppointments());
    }

    // ✅ Get appointment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Appointment> getById(@PathVariable String id) {
        return ResponseEntity.ok(service.getAppointmentById(id));
    }

    // ✅ Create appointment with validation
    @PostMapping
    public ResponseEntity<Appointment> create(@Valid @RequestBody Appointment appointment) {
        return ResponseEntity.ok(service.createAppointment(appointment));
    }
}