package com.health.appointment.producer;

import com.health.appointment.entity.Appointment;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentProducer {

    private final KafkaTemplate<String, Appointment> kafkaTemplate;

    public void publishAppointment(Appointment appointment) {
        kafkaTemplate.send("appointment-created", appointment);
    }
}