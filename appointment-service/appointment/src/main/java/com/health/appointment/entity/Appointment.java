// package com.health.appointment.entity;

// import jakarta.persistence.*;
// import java.time.LocalDateTime;
// import lombok.Data;

// @Entity
// @Table(name = "appointments",
//         indexes = {
//                 @Index(name = "idx_patient_email", columnList = "patientEmail"),
//                 @Index(name = "idx_appointment_time", columnList = "appointmentTime")
//         })
// @Data
// public class Appointment {

//     @Id
//     @GeneratedValue(strategy = GenerationType.UUID)
//     private String id;

//     private String patientName;
//     private String patientEmail;
//     private String doctorName;
//     private LocalDateTime appointmentTime;
// }
package com.health.appointment.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments",
        indexes = {
                @Index(name = "idx_patient_email", columnList = "patientEmail"),
                @Index(name = "idx_appointment_time", columnList = "appointmentTime")
        })
@Data
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank(message = "Patient name is required")
    private String patientName;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String patientEmail;

    @NotBlank(message = "Doctor name is required")
    private String doctorName;

    @NotNull(message = "Appointment time is required")
    private LocalDateTime appointmentTime;
}