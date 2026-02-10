package com.tradingpsy.backend.config;

import com.tradingpsy.backend.entity.User;
import com.tradingpsy.backend.model.Role;
import com.tradingpsy.backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String adminEmail = "admin@email.com";
            if (userRepository.findByEmail(adminEmail).isEmpty()) {
                User admin = new User();
                admin.setEmail(adminEmail);
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(Role.ADMIN);
                admin.setFirstName("Admin");
                admin.setLastName("User");
                admin.setDob(LocalDate.of(1990, 1, 1));
                userRepository.save(admin);
                System.out.println("Standard-Admin erstellt: " + adminEmail);
            }
        };
    }
}
