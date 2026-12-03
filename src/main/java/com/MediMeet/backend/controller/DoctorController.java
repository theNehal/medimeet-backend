package com.MediMeet.backend.controller;

import com.MediMeet.backend.model.Doctor;
import com.MediMeet.backend.service.DoctorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.MediMeet.backend.dto.DoctorResponse;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

//    @GetMapping
//    public List<Doctor> getAllDoctors() {
//        return doctorService.getAllDoctors();
//    }
    @GetMapping
    public List<DoctorResponse> getAllDoctors() {
        return doctorService.getAllDoctors()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
//    @GetMapping("/{id}")
//    public Doctor getDoctor(@PathVariable int id) {
//        return doctorService.getDoctorById(id);
//    }
    @GetMapping("/{id}")
    public DoctorResponse getDoctor(@PathVariable int id) {
        Doctor doctor = doctorService.getDoctorById(id);
        return convertToResponse(doctor);
    }
//    @PostMapping
//    public Doctor addDoctor(@RequestBody Doctor doctor) {
//        return doctorService.addDoctor(doctor);
//    }
    @PostMapping
    public DoctorResponse addDoctor(@RequestBody Doctor doctor) {
        Doctor savedDoctor = doctorService.addDoctor(doctor);
        return convertToResponse(savedDoctor);
    }
//    @PutMapping("/{id}")
//    public Doctor updateDoctor(@PathVariable int id, @RequestBody Doctor doctor) {
//        return doctorService.updateDoctor(id, doctor);
//    }
    @PutMapping("/{id}")
    public DoctorResponse updateDoctor(
            @PathVariable int id,
            @RequestBody Doctor doctor) {

        Doctor updatedDoctor = doctorService.updateDoctor(id, doctor);
        return convertToResponse(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    public String deleteDoctor(@PathVariable int id) {
        return doctorService.deleteDoctor(id) ? "Doctor deleted" : "Doctor not found";
    }

//    @GetMapping("/specialization/{specialization}")
//    public List<Doctor> getBySpecialization(@PathVariable String specialization) {
//        return doctorService.findBySpecialization(specialization);
//    }
//    private DoctorResponse convertToResponse(Doctor doctor) {
//        return new DoctorResponse(
//                doctor.getId(),
//                doctor.getName(),
//                doctor.getSpecialization(),
//                doctor.getAvailable_days(),
//                doctor.getEmail(),
//                doctor.getCreated_at(),
//                doctor.getUpdated_at()
//        );
//    }
    @GetMapping("/specialization/{specialization}")
    public List<DoctorResponse> getBySpecialization(
            @PathVariable String specialization) {

        return doctorService.findBySpecialization(specialization)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    private DoctorResponse convertToResponse(Doctor doctor) {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getName(),
                doctor.getSpecialization(),
                doctor.getAvailable_days(),
                doctor.getEmail(),
                doctor.getCreated_at(),
                doctor.getUpdated_at()
        );
    }
}
