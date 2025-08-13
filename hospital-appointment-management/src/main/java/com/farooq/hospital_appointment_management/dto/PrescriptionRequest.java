package com.farooq.hospital_appointment_management.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionRequest {
    private Long appointmentId;
    private String medicineDetails;
    private String instructions;
}

