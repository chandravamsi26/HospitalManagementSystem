package com.hms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/test/admin")
    public String adminOnly() {
        return "Hello Admin!";
    }

    @GetMapping("/test/doctor")
    public String doctorOnly() {
        return "Hello Doctor!";
    }

    @GetMapping("/test/patient")
    public String patientOnly() {
        return "Hello Patient!";
    }
}
