package com.MediMeet.backend.controller;

import com.MediMeet.backend.model.Appointment;
import com.MediMeet.backend.service.AppointmentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

//    @PostMapping
//    public Appointment bookAppointment(@RequestBody Appointment appointment) {
//        return appointmentService.bookAppointment(appointment);
//    }
    @PostMapping
    public Appointment bookAppointment(
            @RequestBody Appointment appointment,
            Authentication authentication) {

        String email = authentication.getName();

        return appointmentService.bookAppointment(appointment, email);
    }
    @GetMapping
    public List<Appointment> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    //@GetMapping("/patient/{patientId}")
    //public List<Appointment> getByPatient(@PathVariable int patientId) {
     //   return appointmentService.getAppointmentsByPatient(patientId);
    //}
    @GetMapping("/my")
    public List<Appointment> getMyAppointments(
            Authentication authentication) {

        String email = authentication.getName();

        return appointmentService.getAppointmentsByPatientEmail(email);
    }

//    @GetMapping("/doctor/{doctorId}")
//    public List<Appointment> getByDoctor(@PathVariable int doctorId) {
//        return appointmentService.getAppointmentsByDoctor(doctorId);
//    }
    @GetMapping("/doctor")
    public List<Appointment> getByDoctor(Authentication authentication) {

        String email = authentication.getName();

        return appointmentService.getAppointmentsByDoctorEmail(email);
    }
//    @PutMapping("/{id}/status/{status}")
//    public Appointment updateStatus(
//            @PathVariable int id,
//            @PathVariable String status,
//            Authentication authentication) {
//
//        String email = authentication.getName();
//
//        return appointmentService.updateAppointmentStatus(id, status, email);
//    }
    @PutMapping("/{id}/status/{status}")
    public Appointment updateStatus(
            @PathVariable int id,
            @PathVariable String status,
            Authentication authentication) {

        String email = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        return appointmentService.updateAppointmentStatus(
                id, status, email, isAdmin);
    }

//    @PutMapping("/{id}/status/{status}")
//    public Appointment updateStatus(@PathVariable int id, @PathVariable String status) {
//        return appointmentService.updateAppointmentStatus(id, status);
//    }

//    @DeleteMapping("/{id}")
//    public String deleteAppointment(@PathVariable int id) {
//        boolean deleted = appointmentService.deleteAppointment(id);
//        return deleted ? "Appointment deleted" : "Appointment not found";
//    }
    @DeleteMapping("/{id}")
    public String deleteAppointment(
            @PathVariable int id,
            Authentication authentication) {

        String email = authentication.getName();

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean deleted = appointmentService.deleteAppointment(
                id, email, isAdmin
        );

        return deleted ? "Appointment deleted" : "Appointment not found";
    }
}
