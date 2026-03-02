package com.health.appointment.service;

import com.health.appointment.entity.Appointment;
import com.health.appointment.producer.AppointmentProducer;
import com.health.appointment.repository.AppointmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List; // Added this import

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository repository;
    private final AppointmentProducer producer;

    public Appointment createAppointment(Appointment appointment) {
        Appointment saved = repository.save(appointment);
        producer.publishAppointment(saved);
        return saved;
    }

    // --- NEW METHODS ADDED BELOW ---

    public List<Appointment> getAllAppointments() {
        return repository.findAll();
    }

    public Appointment getAppointmentById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
    }
}