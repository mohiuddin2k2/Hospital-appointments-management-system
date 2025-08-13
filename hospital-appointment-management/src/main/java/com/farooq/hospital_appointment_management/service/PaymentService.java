package com.farooq.hospital_appointment_management.service;


import com.farooq.hospital_appointment_management.dto.PaymentRequest;
import com.farooq.hospital_appointment_management.entities.Appointment;
import com.farooq.hospital_appointment_management.entities.Payment;
import com.farooq.hospital_appointment_management.exception.ResourceNotFoundException;
import com.farooq.hospital_appointment_management.repository.AppointmentRepository;
import com.farooq.hospital_appointment_management.repository.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepo;
    private final AppointmentRepository appointmentRepo;

    public PaymentService(PaymentRepository paymentRepo, AppointmentRepository appointmentRepo) {
        this.paymentRepo = paymentRepo;
        this.appointmentRepo = appointmentRepo;
    }

    @Transactional
    public Payment create(PaymentRequest req) {
        Appointment appt = appointmentRepo.findById(req.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + req.getAppointmentId()));

        Payment payment = Payment.builder()
                .appointment(appt)
                .amount(req.getAmount())
                .paymentMethod(req.getPaymentMethod())
                .paymentDate(LocalDateTime.now())
                .build();

        return paymentRepo.save(payment);
    }

    public Payment getById(Long id) {
        return paymentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id));
    }
}
