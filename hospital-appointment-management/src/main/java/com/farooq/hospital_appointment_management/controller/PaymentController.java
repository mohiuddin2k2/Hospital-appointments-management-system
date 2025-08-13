package com.farooq.hospital_appointment_management.controller;

import com.farooq.hospital_appointment_management.dto.PaymentRequest;
import com.farooq.hospital_appointment_management.entities.Payment;
import com.farooq.hospital_appointment_management.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:3000")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) { this.paymentService = paymentService; }

    @PostMapping
    public ResponseEntity<Payment> pay(@RequestBody PaymentRequest req) {
        return ResponseEntity.ok(paymentService.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> get(@PathVariable Long id) {
        return ResponseEntity.ok(paymentService.getById(id));
    }
}
