package com.vedanth.student.controller;

import com.vedanth.student.model.Role;
import com.vedanth.student.model.User;
import com.vedanth.student.repository.RoleRepository;
import com.vedanth.student.repository.UserRepository;
import com.vedanth.student.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.vedanth.student.dto.SignupRequest;
import com.vedanth.student.dto.LoginRequest;

import java.util.Map;
import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Signup endpoint
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Username already exists"));
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        // Ensure roles are stored as ROLE_USER / ROLE_ADMIN
        String roleName = request.getRole() != null ? request.getRole() : "ROLE_USER";
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new RuntimeException("Role not found"));

        user.setRoles(Set.of(role));
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), role.getName());

        return ResponseEntity.ok(Map.of(
                "message", "User registered successfully",
                "token", token,
                "role", role.getName()
        ));
    }

    // ✅ Login endpoint
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Invalid username or password"));
        }

        // Get first role (simplified)
        String role = user.getRoles().iterator().next().getName();
        String token = jwtUtil.generateToken(user.getUsername(), role);

        return ResponseEntity.ok(Map.of(
                "token", token,
                "role", role
        ));
    }
}