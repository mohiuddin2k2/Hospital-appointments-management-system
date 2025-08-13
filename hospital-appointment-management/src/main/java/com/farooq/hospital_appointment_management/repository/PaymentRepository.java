package com.farooq.hospital_appointment_management.repository;


import com.farooq.hospital_appointment_management.entities.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
