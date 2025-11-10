package com.hms.doctorService.repository;

import com.hms.doctorService.model.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class DoctorRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // ✅ Map DB rows to Doctor objects
    private static class DoctorRowMapper implements RowMapper<Doctor> {
        @Override
        public Doctor mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Doctor.Builder()
                    .doctorId(rs.getLong("doctor_id"))
                    .name(rs.getString("name"))
                    .email(rs.getString("email"))
                    .phone(rs.getString("phone"))
                    .department(rs.getString("department"))
                    .specialization(rs.getString("specialization"))
                    .build();
        }
    }

    public List<Doctor> findAll() {
        return jdbcTemplate.query("SELECT * FROM doctors", new DoctorRowMapper());
    }

    public Optional<Doctor> findById(Long id) {
        List<Doctor> result = jdbcTemplate.query("SELECT * FROM doctors WHERE doctor_id = ?", new DoctorRowMapper(), id);
        return result.stream().findFirst();
    }

    public List<Doctor> findByDepartment(String department) {
        String sql = "SELECT * FROM doctors WHERE LOWER(department) LIKE LOWER(?)";
        return jdbcTemplate.query(sql, new DoctorRowMapper(), "%" + department + "%");
    }

    public List<Doctor> findBySpecialization(String specialization) {
        String sql = "SELECT * FROM doctors WHERE LOWER(specialization) LIKE LOWER(?)";
        return jdbcTemplate.query(sql, new DoctorRowMapper(), "%" + specialization + "%");
    }

    public int save(Doctor doctor) {
        String sql = "INSERT INTO doctors (name, email, phone, department, specialization, created_at) VALUES (?, ?, ?, ?, ?, CURDATE())";
        return jdbcTemplate.update(sql,
                doctor.getName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getDepartment(),
                doctor.getSpecialization());
    }

    public int delete(Long id) {
        String sql = "DELETE FROM doctors WHERE doctor_id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
