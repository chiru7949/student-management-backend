package com.vedanth.student.dto;

public class SignupRequest {
    private String username;
    private String password;
    private String role; // optional: ROLE_USER or ROLE_ADMIN

    // ✅ Add getters and setters
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
}