package com.MediMeet.backend.controller;

import com.MediMeet.backend.model.Patient;
import com.MediMeet.backend.service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.MediMeet.backend.dto.PatientResponse;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.core.Authentication;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

//    @GetMapping
//    public List<Patient> getAllPatients() {
//        return patientService.getAllPatients();
//    }
    @GetMapping
    public List<PatientResponse> getAllPatients() {
        return patientService.getAllPatients()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
//    @GetMapping("/{id}")
//    public Patient getPatient(@PathVariable int id) {
//        return patientService.getPatientById(id);
//    }
//    @GetMapping("/{id}")
//    public PatientResponse getPatient(@PathVariable int id) {
//        Patient patient = patientService.getPatientById(id);
//        return convertToResponse(patient);
//    }
    @GetMapping("/{id}")
    public PatientResponse getPatient(
            @PathVariable int id,
            Authentication authentication) {

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !patientService.isPatientOwner(id, authentication.getName())) {
            throw new AccessDeniedException("You are not authorized to access this patient");
        }

        return convertToResponse(patient);
    }
//    @PostMapping
//    public Patient addPatient(@RequestBody Patient patient) {
//        return patientService.addPatient(patient);
//    }
    @PostMapping
    public PatientResponse addPatient(@RequestBody Patient patient) {
        Patient savedPatient = patientService.addPatient(patient);
        return convertToResponse(savedPatient);
    }

//    @PutMapping("/{id}")
//    public Patient updatePatient(
//            @PathVariable int id,
//            @RequestBody Patient patient
//    ) {
//        return patientService.updatePatient(id, patient);
//    }
//    @PutMapping("/{id}")
//    public PatientResponse updatePatient(
//            @PathVariable int id,
//            @RequestBody Patient patient
//    ) {
//        Patient updatedPatient = patientService.updatePatient(id, patient);
//        return convertToResponse(updatedPatient);
//    }
    @PutMapping("/{id}")
    public PatientResponse updatePatient(
            @PathVariable int id,
            @RequestBody Patient patient,
            Authentication authentication) {

        Patient existing = patientService.getPatientById(id);

        if (existing == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !patientService.isPatientOwner(id, authentication.getName())) {
            throw new AccessDeniedException("You are not authorized to update this patient");
        }

        Patient updatedPatient = patientService.updatePatient(id, patient);

        return convertToResponse(updatedPatient);
    }
//    @DeleteMapping("/{id}")
//    public String deletePatient(@PathVariable int id) {
//        boolean deleted = patientService.deletePatient(id);
//        return deleted ? "Patient deleted" : "Patient not found";
//    }
    @DeleteMapping("/{id}")
    public String deletePatient(
            @PathVariable int id,
            Authentication authentication) {

        Patient patient = patientService.getPatientById(id);

        if (patient == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found");
        }

        boolean isAdmin = authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin && !patientService.isPatientOwner(id, authentication.getName())) {
            throw new AccessDeniedException("You are not authorized to delete this patient");
        }

        patientService.deletePatient(id);
        return "Patient deleted successfully";
    }
    private PatientResponse convertToResponse(Patient patient) {
        return new PatientResponse(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),

                patient.getPhone(),
                patient.getDate_of_birth(),
                patient.getGender(),
                patient.getCreated_at(),
                patient.getUpdated_at()
        );
    }
}
