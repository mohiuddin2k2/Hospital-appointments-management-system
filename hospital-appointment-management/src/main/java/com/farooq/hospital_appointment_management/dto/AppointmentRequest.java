package com.farooq.hospital_appointment_management.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentRequest {
    private Long doctorId;
    private Long patientId;
    // ISO format: 2025-08-12T14:30:00
    private String appointmentDate;
}
