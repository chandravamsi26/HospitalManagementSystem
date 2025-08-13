package com.hms.controller;

import com.hms.entity.User;
import com.hms.service.AdminService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/pending-doctors")
    public List<User> getPendingDoctors() {
        return adminService.getPendingDoctors();
    }

    @PostMapping("/approve-doctor/{id}")
    public Map<String, String> approveDoctor(@PathVariable Long id) {
        return adminService.approveDoctor(id);
    }
}
