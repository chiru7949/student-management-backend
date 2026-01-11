package com.vedanth.student.service;

import com.vedanth.student.dao.StudentDao;
import com.vedanth.student.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private static final Logger log = LoggerFactory.getLogger(StudentService.class);
    private final StudentDao dao;

    public StudentService(StudentDao dao) { this.dao = dao; }

    public List<Student> getAllStudents() {
        log.info("Fetching all students");
        return dao.findAll();
    }

    public Student getStudentById(int id) {
        log.info("Fetching student by id={}", id);
        return dao.findById(id);
    }

    public Student addStudent(Student student) {
        log.info("Adding student name={}, email={}", student.getName(), student.getEmail());
        return dao.save(student);
    }

    public Student updateStudent(int id, Student student) {
        log.info("Updating student id={} with name={}, email={}", id, student.getName(), student.getEmail());
        return dao.update(id, student);
    }

    public void deleteStudent(int id) {
        log.warn("Deleting student id={}", id);
        dao.delete(id);
    }

    public java.util.Map<String, Object> getStatistics() {
        log.info("Fetching statistics");
        return java.util.Map.of(
                "branchStats", dao.branchStats(),
                "overallStats", dao.overallStats()
        );
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.withUsername("admin")
                .password("{noop}admin123") // {noop} means plain text, for demo only
                .roles("ADMIN")
                .build();

        UserDetails user = User.withUsername("vedanth")
                .password("{noop}password123")
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }



}