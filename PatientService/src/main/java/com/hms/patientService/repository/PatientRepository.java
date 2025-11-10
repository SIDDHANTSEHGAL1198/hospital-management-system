package com.hms.patientService.repository;

import com.hms.patientService.model.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class PatientRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Map rows from DB to Patient object
    private static class PatientRowMapper implements RowMapper<Patient> {
        @Override
        public Patient mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Patient.Builder()
                    .id(rs.getLong("id"))
                    .name(rs.getString("name"))
                    .email(rs.getString("email"))
                    .phone(rs.getString("phone"))
                    .dob(rs.getDate("dob").toLocalDate())
                    .build();
        }
    }

    public List<Patient> findAll() {
        return jdbcTemplate.query("SELECT * FROM patients", new PatientRowMapper());
    }

    public List<Patient> findByName(String name) {
        return jdbcTemplate.query("SELECT * FROM patients WHERE LOWER(name) LIKE LOWER(?)",
                new PatientRowMapper(), "%" + name + "%");
    }

    public Optional<Patient> findById(Long id) {
        List<Patient> list = jdbcTemplate.query("SELECT * FROM patients WHERE id = ?",
                new PatientRowMapper(), id);
        return list.stream().findFirst();
    }

    public int save(Patient patient) {
        return jdbcTemplate.update(
                "INSERT INTO patients (name, email, phone, dob) VALUES (?, ?, ?, ?)",
                patient.getName(), patient.getEmail(), patient.getPhone(), patient.getDob());
    }
}

