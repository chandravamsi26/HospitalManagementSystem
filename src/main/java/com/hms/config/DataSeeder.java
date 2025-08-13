package com.hms.config;

import com.hms.entity.Role;
import com.hms.entity.User;
import com.hms.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;

    public DataSeeder(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@gmail.com")) {
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
            User admin = User.builder()
                    .email("admin@gmail.com")
                    .password(encoder.encode("Admin@123"))
                    .role(Role.ROLE_ADMIN)
                    .enabled(true)
                    .build();
            userRepository.save(admin);
            System.out.println("Admin account created: admin@gmail.com / Admin@123");
        }
    }
}
