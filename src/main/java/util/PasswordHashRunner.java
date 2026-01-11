package com.vedanth.student.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

//@Configuration
public class PasswordHashRunner {
    @Bean
    CommandLineRunner printHashes() {
        return args -> {
            BCryptPasswordEncoder enc = new BCryptPasswordEncoder();
            System.out.println("vedanth/password123 -> " + enc.encode("password123"));
            System.out.println("admin/admin123     -> " + enc.encode("admin123"));
        };
    }
}