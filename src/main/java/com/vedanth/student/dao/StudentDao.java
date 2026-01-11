package com.vedanth.student.dao;

import com.vedanth.student.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentDao {
    private static final Logger log = LoggerFactory.getLogger(StudentDao.class);
    private final JdbcTemplate jdbcTemplate;

    public StudentDao(JdbcTemplate jdbcTemplate) { this.jdbcTemplate = jdbcTemplate; }

    public List<Student> findAll() {
        log.debug("Query: SELECT * FROM students");
        return jdbcTemplate.query("SELECT * FROM students", (rs, rowNum) -> {
            Student s = new Student();
            s.setId(rs.getInt("id"));
            s.setName(rs.getString("name"));
            s.setEmail(rs.getString("email"));
            s.setAge(rs.getInt("age"));
            s.setBranch(rs.getString("branch"));
            return s;
        });
    }

    public Student findById(int id) {
        try {
            log.debug("Query: SELECT * FROM students WHERE id = {}", id);
            return jdbcTemplate.queryForObject(
                    "SELECT * FROM students WHERE id = ?",
                    (rs, rowNum) -> {
                        Student s = new Student();
                        s.setId(rs.getInt("id"));
                        s.setName(rs.getString("name"));
                        s.setEmail(rs.getString("email"));
                        s.setAge(rs.getInt("age"));
                        s.setBranch(rs.getString("branch"));
                        return s;
                    },
                    id
            );
        } catch (Exception e) {
            log.error("findById failed for id={}: {}", id, e.getMessage());
            throw e;
        }
    }

    public Student save(Student student) {
        log.debug("Insert student name={}, email={}", student.getName(), student.getEmail());
        jdbcTemplate.update(
                "INSERT INTO students(name, email, age, branch) VALUES (?, ?, ?, ?)",
                student.getName(), student.getEmail(), student.getAge(), student.getBranch()
        );
        return student;
    }

    public Student update(int id, Student student) {
        log.debug("Update student id={} -> name={}, email={}, age={}, branch={}",
                id, student.getName(), student.getEmail(), student.getAge(), student.getBranch());
        jdbcTemplate.update(
                "UPDATE students SET name=?, email=?, age=?, branch=? WHERE id=?",
                student.getName(), student.getEmail(), student.getAge(), student.getBranch(), id
        );
        student.setId(id);
        return student;
    }

    public void delete(int id) {
        log.debug("Delete student id={}", id);
        jdbcTemplate.update("DELETE FROM students WHERE id=?", id);
    }

    public Map<String, Long> branchStats() {
        log.debug("Stats query: SELECT branch, COUNT(*) FROM students GROUP BY branch");
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT branch, COUNT(*) AS count FROM students GROUP BY branch"
        );
        Map<String, Long> stats = new HashMap<>();
        for (Map<String, Object> row : rows) {
            stats.put((String) row.get("branch"), ((Number) row.get("count")).longValue());
        }
        return stats;
    }

    public Map<String, Object> overallStats() {
        log.debug("Stats query: COUNT(*) and AVG(age)");
        Integer total = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM students", Integer.class);
        Double avgAge = jdbcTemplate.queryForObject("SELECT AVG(age) FROM students", Double.class);
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalStudents", total);
        stats.put("averageAge", avgAge);
        return stats;
    }
}