package com.MediMeet.backend.controller;

import com.MediMeet.backend.model.Admin;
import com.MediMeet.backend.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import com.MediMeet.backend.dto.AdminResponse;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

//    @PostMapping
//    public Admin addAdmin(@RequestBody Admin admin) {
//        return adminService.addAdmin(admin);
//    }
    @PostMapping
    public AdminResponse addAdmin(@RequestBody Admin admin) {
        Admin savedAdmin = adminService.addAdmin(admin);
        return convertToResponse(savedAdmin);
    }

//    @GetMapping
//    public List<Admin> getAllAdmins() {
//        return adminService.getAllAdmins();
//    }
    @GetMapping
    public List<AdminResponse> getAllAdmins() {
        return adminService.getAllAdmins()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

//    @GetMapping("/{email}")
//    public Admin getAdminByEmail(@PathVariable String email) {
//        return adminService.getByEmail(email);
//    }
    @GetMapping("/{email}")
    public AdminResponse getAdminByEmail(@PathVariable String email) {
        Admin admin = adminService.getByEmail(email);
        return convertToResponse(admin);
    }
    private AdminResponse convertToResponse(Admin admin) {
        return new AdminResponse(
                admin.getId(),
                admin.getName(),
                admin.getEmail(),
                admin.getRole(),
                admin.getCreated_at(),
                admin.getUpdated_at()
        );
    }
}
