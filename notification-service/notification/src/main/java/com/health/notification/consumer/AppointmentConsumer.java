package com.health.notification.consumer;

import com.health.notification.entity.Notification;
import com.health.notification.repository.NotificationRepository;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentConsumer {

    private final NotificationRepository repository;

    @KafkaListener(topics = "appointment-created", groupId = "notification-group")
    public void consume(AppointmentEvent event) {

        Notification notification = new Notification();
        notification.setPatientEmail(event.getPatientEmail());
        notification.setMessage(
                "Appointment confirmed with Dr. " + event.getDoctorName()
        );
        notification.setSentAt(LocalDateTime.now());

        repository.save(notification);

        System.out.println("Notification created for: " + event.getPatientEmail());
    }
}