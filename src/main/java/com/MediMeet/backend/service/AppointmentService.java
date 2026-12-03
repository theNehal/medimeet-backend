package com.MediMeet.backend.service;

import com.MediMeet.backend.model.Appointment;
import com.MediMeet.backend.model.Doctor;
import com.MediMeet.backend.model.Patient;
import com.MediMeet.backend.repository.AppointmentRepository;
import com.MediMeet.backend.repository.DoctorRepository;
import com.MediMeet.backend.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.security.access.AccessDeniedException;

@Service
public class AppointmentService {

    private final AppointmentRepository appointmentRepo;
    private final PatientRepository patientRepo;
    private final DoctorRepository doctorRepo;

    public AppointmentService(AppointmentRepository appointmentRepo,
                              PatientRepository patientRepo,
                              DoctorRepository doctorRepo) {
        this.appointmentRepo = appointmentRepo;
        this.patientRepo = patientRepo;
        this.doctorRepo = doctorRepo;
    }
    public List<Appointment> getAppointmentsByDoctorEmail(String email) {

        Doctor doctor = doctorRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        return appointmentRepo.findByDoctor(doctor);
    }

    // ------------------ CREATE APPOINTMENT ----------------------
    public Appointment bookAppointment(Appointment appointment,String email) {
        if (appointment == null ||
                appointment.getDoctor() == null ||
                appointment.getAppointmentDate() == null) {
            return null;
        }

        // Validate patient
//        Patient patient = patientRepo.findById(appointment.getPatient().getId()).orElse(null);
//        if (patient == null) return null;
        // Get patient from authenticated user's email
        Patient patient = patientRepo.findByEmail(email).orElse(null);

        if (patient == null) {
            return null;
        }

        appointment.setPatient(patient);

        // Validate doctor
//        Doctor doctor = doctorRepo.findById(appointment.getDoctor().getId()).orElse(null);
//        if (doctor == null) return null;
        // Validate doctor
        Doctor doctor = doctorRepo.findById(
                appointment.getDoctor().getId()
        ).orElse(null);

        if (doctor == null) {
            return null;
        }

        appointment.setDoctor(doctor);

        // Check appointment conflicts (optional)
        LocalDateTime apptTime = appointment.getAppointmentDate();
        List<Appointment> conflicts = appointmentRepo
                .findByDoctorAndAppointmentDateBetween(
                        doctor,
                        apptTime.minusMinutes(29),
                        apptTime.plusMinutes(29)
                );

        if (!conflicts.isEmpty()) {
            return null; // conflict found
        }

        return appointmentRepo.save(appointment);
    }

    // Get all appointments (Admin only)
    public List<Appointment> getAllAppointments() {
        return appointmentRepo.findAll();
    }

    // Get all appointments for a patient
    public List<Appointment> getAppointmentsByPatient(int patientId) {
        Patient patient = patientRepo.findById(patientId).orElse(null);
        if (patient == null) return null;

        return appointmentRepo.findByPatient(patient);
    }

    // Get all appointments for a doctor
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        Doctor doctor = doctorRepo.findById(doctorId).orElse(null);
        if (doctor == null) return null;

        return appointmentRepo.findByDoctor(doctor);
    }

    public Appointment updateAppointmentStatus(int apptId, String status) {
        Appointment appt = appointmentRepo.findById(apptId).orElse(null);
        if (appt == null) return null;

        appt.setStatus(status);
        return appointmentRepo.save(appt);
    }

//    public boolean deleteAppointment(int id) {
//        if (!appointmentRepo.existsById(id)) return false;
//        appointmentRepo.deleteById(id);
//        return true;
//    }
    public boolean deleteAppointment(int id, String email, boolean isAdmin) {

        Appointment appointment = appointmentRepo.findById(id).orElse(null);

        if (appointment == null) {
            return false;
        }

        boolean isPatient = appointment.getPatient()
                .getEmail().equals(email);

//        if (!isAdmin && !isPatient) {
//            throw new AccessDeniedException(
//                    "You are not authorized to delete this appointment"
//            );
//        }
        if (!isAdmin && !isPatient) {
            throw new AccessDeniedException(
                    "You are not authorized to delete this appointment"
            );
        }

        appointmentRepo.delete(appointment);
        return true;
    }
    public List<Appointment> getAppointmentsByPatientEmail(String email) {
        return appointmentRepo.findByPatient_Email(email);
    }
    public Appointment updateAppointmentStatus(int id, String status, String email,boolean isAdmin) {

        Appointment appointment = appointmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));

        boolean isDoctor = appointment.getDoctor().getEmail().equals(email);

        //boolean isAdmin = false; // We'll add proper admin role checking next.

        if (!isDoctor && !isAdmin) {
            throw new RuntimeException("You are not authorized to update this appointment");
        }

        appointment.setStatus(status);

        return appointmentRepo.save(appointment);
    }
}

