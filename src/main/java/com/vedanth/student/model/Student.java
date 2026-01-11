package com.vedanth.student.model;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class Student {
    private int id;
    @NotBlank(message = "Name is required")
    private String name;
    @Email(message = "Email must be valid")
    private String email;
    @Min(value =18, message = "Age must be at least 18")
    @Max(value =32, message = "Age must not exceed 32")
    private int age;
    @NotBlank(message = "Branch is required")
    private String branch;

    public Student() {}
    public Student(int id, String name, String email, int age, String branch) {
        this.id = id; this.name = name; this.email = email; this.age = age; this.branch = branch;
    }

    public int getId() { return id; } public void setId(int id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public int getAge() { return age; } public void setAge(int age) { this.age = age; }
    public String getBranch() { return branch; } public void setBranch(String branch) { this.branch = branch; }


}