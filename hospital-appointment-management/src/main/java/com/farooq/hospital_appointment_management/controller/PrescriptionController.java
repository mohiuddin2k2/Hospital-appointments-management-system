package com.farooq.hospital_appointment_management.controller;

import com.farooq.hospital_appointment_management.dto.PrescriptionRequest;
import com.farooq.hospital_appointment_management.entities.Prescription;
import com.farooq.hospital_appointment_management.service.PrescriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prescriptions")
@CrossOrigin(origins = "http://localhost:3000")
public class PrescriptionController {
    private final PrescriptionService prescriptionService;

    public PrescriptionController(PrescriptionService prescriptionService) { this.prescriptionService = prescriptionService; }

    @PostMapping
    public ResponseEntity<Prescription> create(@RequestBody PrescriptionRequest req) {
        return ResponseEntity.ok(prescriptionService.create(req));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> get(@PathVariable Long id) {
        return ResponseEntity.ok(prescriptionService.getById(id));
    }
}
