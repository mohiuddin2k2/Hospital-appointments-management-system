package com.farooq.hospital_appointment_management.entities;



import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Appointment appointment;

    private double amount;
    private String paymentMethod; // CASH, CARD, UPI
    private LocalDateTime paymentDate;
}
