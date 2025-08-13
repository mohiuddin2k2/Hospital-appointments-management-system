package com.farooq.hospital_appointment_management.repository;


import com.farooq.hospital_appointment_management.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {
}
