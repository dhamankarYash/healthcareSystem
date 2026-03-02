package com.health.notification.consumer;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class AppointmentEvent {

    private String id;
    private String patientName;
    private String patientEmail;
    private String doctorName;
    private LocalDateTime appointmentTime;
}