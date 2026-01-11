package com.vedanth.student.controller;

import com.vedanth.student.model.Student;
import com.vedanth.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @GetMapping
    public List<Student> getAllStudents() { return service.getAllStudents(); }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) { return service.getStudentById(id); }

    @PostMapping
    public Student addStudent(@Valid @RequestBody Student student) { return service.addStudent(student); }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable int id, @Valid @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) { service.deleteStudent(id); }

    @GetMapping("/statistics")
    public Map<String, Object> getStatistics() { return service.getStatistics(); }

}