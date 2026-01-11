package dao;

import model.Student;
import util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao {

    // CREATE: Insert a new student
    public int insert(Student student) throws SQLException {
        String sql = "INSERT INTO students (name, email, age, branch) VALUES (?, ?, ?, ?)";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getBranch());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1); // return generated ID
                }
            }
        }
        return -1; // fallback if insert fails
    }

    // READ: Get all students
    public List<Student> findAll() throws SQLException {
        String sql = "SELECT id, name, email, age, branch FROM students";
        List<Student> list = new ArrayList<>();
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student s = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("age"),
                        rs.getString("branch")
                );
                list.add(s);
            }
        }
        return list;
    }

    // UPDATE: Modify student details by ID
    public boolean update(Student student) throws SQLException {
        String sql = "UPDATE students SET name=?, email=?, age=?, branch=? WHERE id=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getBranch());
            ps.setInt(5, student.getId());

            int rows = ps.executeUpdate();
            return rows > 0; // true if update succeeded
        }
    }

    // DELETE: Remove student by ID
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE id=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            return rows > 0; // true if delete succeeded
        }
    }

    // FIND by ID
    public Student findById(int id) throws SQLException {
        String sql = "SELECT id, name, email, age, branch FROM students WHERE id=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getString("branch")
                    );
                }
            }
        }
        return null; // not found
    }

    // FIND by Email
    public Student findByEmail(String email) throws SQLException {
        String sql = "SELECT id, name, email, age, branch FROM students WHERE email=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getInt("age"),
                            rs.getString("branch")
                    );
                }
            }
        }
        return null; // not found
    }

    // STATISTICS: Count and average age per branch
    public List<String> getBranchStatistics() throws SQLException {
        String sql = "SELECT branch, COUNT(*) AS total_students, AVG(age) AS average_age FROM students GROUP BY branch";
        List<String> stats = new ArrayList<>();
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String line = String.format("Branch: %s | Total: %d | Avg Age: %.2f",
                        rs.getString("branch"),
                        rs.getInt("total_students"),
                        rs.getDouble("average_age"));
                stats.add(line);
            }
        }
        return stats;
    }


    // Overall statistics: total students, oldest, youngest
    public String getOverallStatistics() throws SQLException {
        String sql = "SELECT COUNT(*) AS total, MAX(age) AS oldest, MIN(age) AS youngest FROM students";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return String.format("Total Students: %d | Oldest Age: %d | Youngest Age: %d",
                        rs.getInt("total"),
                        rs.getInt("oldest"),
                        rs.getInt("youngest"));
            }
        }
        return "No data available.";
    }
}