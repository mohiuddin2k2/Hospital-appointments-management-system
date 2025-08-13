package com.farooq.hospital_appointment_management.service;

import com.farooq.hospital_appointment_management.entities.Patient;
import com.farooq.hospital_appointment_management.exception.ResourceNotFoundException;
import com.farooq.hospital_appointment_management.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    private final PatientRepository patientRepo;

    public PatientService(PatientRepository patientRepo) {
        this.patientRepo = patientRepo;
    }

    public Patient create(Patient p) {
        return patientRepo.save(p);
    }

    public List<Patient> getAll() {
        return patientRepo.findAll();
    }

    public Patient getById(Long id) {
        return patientRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + id));
    }

    public Patient update(Long id, Patient update) {
        Patient existing = getById(id);
        existing.setName(update.getName());
        existing.setAge(update.getAge());
        existing.setGender(update.getGender());
        existing.setPhone(update.getPhone());
        existing.setAddress(update.getAddress());
        return patientRepo.save(existing);
    }

    public void delete(Long id) {
        patientRepo.deleteById(id);
    }
}
