package com.farooq.hospital_appointment_management.service;

import com.farooq.hospital_appointment_management.dto.AppointmentRequest;
import com.farooq.hospital_appointment_management.entities.Appointment;
import com.farooq.hospital_appointment_management.entities.Doctor;
import com.farooq.hospital_appointment_management.entities.Patient;
import com.farooq.hospital_appointment_management.exception.ResourceNotFoundException;
import com.farooq.hospital_appointment_management.repository.AppointmentRepository;
import com.farooq.hospital_appointment_management.repository.DoctorRepository;
import com.farooq.hospital_appointment_management.repository.PatientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepo;
    private final DoctorRepository doctorRepo;
    private final PatientRepository patientRepo;

    public AppointmentService(AppointmentRepository appointmentRepo, DoctorRepository doctorRepo, PatientRepository patientRepo) {
        this.appointmentRepo = appointmentRepo;
        this.doctorRepo = doctorRepo;
        this.patientRepo = patientRepo;
    }

    @Transactional
    public Appointment bookAppointment(AppointmentRequest req) {
        Doctor doctor = doctorRepo.findById(req.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found: " + req.getDoctorId()));
        Patient patient = patientRepo.findById(req.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found: " + req.getPatientId()));
        LocalDateTime appointmentDate;
        try {
            appointmentDate = LocalDateTime.parse(req.getAppointmentDate());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format. Use ISO_LOCAL_DATE_TIME e.g. 2025-08-12T14:30:00");
        }

        // simple conflict check: same doctor & same exact time slot
        if (appointmentRepo.existsByDoctorIdAndAppointmentDate(doctor.getId(), appointmentDate)) {
            throw new IllegalStateException("Doctor already has an appointment at " + appointmentDate);
        }

        Appointment appt = Appointment.builder()
                .doctor(doctor)
                .patient(patient)
                .appointmentDate(appointmentDate)
                .status("BOOKED")
                .build();

        return appointmentRepo.save(appt);
    }

    public Appointment getById(Long id) {
        return appointmentRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Appointment not found: " + id));
    }

    public List<Appointment> getAll() {
        return appointmentRepo.findAll();
    }

    public List<Appointment> getByDoctor(Long doctorId) {
        return appointmentRepo.findByDoctorId(doctorId);
    }

    public List<Appointment> getByPatient(Long patientId) {
        return appointmentRepo.findByPatientId(patientId);
    }

    @Transactional
    public Appointment updateStatus(Long id, String status) {
        Appointment appt = getById(id);
        appt.setStatus(status);
        return appointmentRepo.save(appt);
    }

    @Transactional
    public Appointment reschedule(Long id, String newDateIso) {
        Appointment appt = getById(id);
        LocalDateTime newDate = LocalDateTime.parse(newDateIso);
        if (appointmentRepo.existsByDoctorIdAndAppointmentDate(appt.getDoctor().getId(), newDate)) {
            throw new IllegalStateException("Doctor already has an appointment at " + newDate);
        }
        appt.setAppointmentDate(newDate);
        appt.setStatus("BOOKED");
        return appointmentRepo.save(appt);
    }

    @Transactional
    public void cancel(Long id) {
        Appointment appt = getById(id);
        appt.setStatus("CANCELED");
        appointmentRepo.save(appt);
    }
}
