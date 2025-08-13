package com.hms.service;

import com.hms.entity.User;
import com.hms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AdminService {

    private final UserRepository userRepository;

    public AdminService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getPendingDoctors() {
        return userRepository.findAll()
                .stream()
                .filter(u -> u.getRole().name().equals("ROLE_DOCTOR") && !u.isEnabled())
                .toList();
    }

    public Map<String, String> approveDoctor(Long id) {
        User doctor = userRepository.findById(id).orElseThrow();
        if (!doctor.getRole().name().equals("ROLE_DOCTOR")) {
            return Map.of("message", "User is not a doctor");
        }
        doctor.setEnabled(true);
        userRepository.save(doctor);
        return Map.of("message", "Doctor approved successfully");
    }
}
