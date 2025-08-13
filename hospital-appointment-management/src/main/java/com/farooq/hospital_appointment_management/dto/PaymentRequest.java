package com.farooq.hospital_appointment_management.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {
    private Long appointmentId;
    private double amount;
    private String paymentMethod; // CASH, CARD, UPI
}
