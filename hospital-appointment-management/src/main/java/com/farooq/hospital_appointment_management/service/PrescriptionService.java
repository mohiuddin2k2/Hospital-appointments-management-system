package com.farooq.hospital_appointment_management.service;



import com.farooq.hospital_appointment_management.dto.PrescriptionRequest;
import com.farooq.hospital_appointment_management.entities.Appointment;
import com.farooq.hospital_appointment_management.entities.Prescription;
import com.farooq.hospital_appointment_management.exception.ResourceNotFoundException;
import com.farooq.hospital_appointment_management.repository.AppointmentRepository;
import com.farooq.hospital_appointment_management.repository.PrescriptionRepository;
import org.springframework.stereotype.Service;

@Service
public class PrescriptionService {
    private final PrescriptionRepository prescriptionRepo;
    private final AppointmentRepository appointmentRepo;

    public PrescriptionService(PrescriptionRepository prescriptionRepo, AppointmentRepository appointmentRepo) {
        this.prescriptionRepo = prescriptionRepo;
        this.appointmentRepo = appointmentRepo;
    }

    public Prescription create(PrescriptionRequest req) {
        Appointment appt = appointmentRepo.findById(req.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + req.getAppointmentId()));

        Prescription pres = Prescription.builder()
                .appointment(appt)
                .medicineDetails(req.getMedicineDetails())
                .instructions(req.getInstructions())
                .build();

        return prescriptionRepo.save(pres);
    }

    public Prescription getById(Long id) {
        return prescriptionRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Prescription not found: " + id));
    }
}
