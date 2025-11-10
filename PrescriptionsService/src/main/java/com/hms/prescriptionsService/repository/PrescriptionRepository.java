package com.hms.prescriptionsService.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.hms.prescriptionsService.model.Prescription;

@Repository
public class PrescriptionRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Prescription mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Prescription.Builder()
                .prescriptionId(rs.getLong("prescription_id"))
                .appointmentId(rs.getLong("appointment_id"))
                .patientId(rs.getLong("patient_id"))
                .doctorId(rs.getLong("doctor_id"))
                .medication(rs.getString("medication"))
                .dosage(rs.getString("dosage"))
                .days(rs.getInt("days"))
                .issuedAt(rs.getTimestamp("issued_at"))
                .build();
    }

    public int save(Prescription prescription) {
        return jdbcTemplate.update(
            "INSERT INTO prescriptions (appointment_id, patient_id, doctor_id, medication, dosage, days) VALUES (?, ?, ?, ?, ?, ?)",
            prescription.getAppointmentId(), prescription.getPatientId(), prescription.getDoctorId(),
            prescription.getMedication(), prescription.getDosage(), prescription.getDays());
    }

    public List<Prescription> findAll() {
        return jdbcTemplate.query("SELECT * FROM prescriptions", this::mapRow);
    }

    public Prescription findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM prescriptions WHERE prescription_id = ?", this::mapRow, id);
    }

    public List<Prescription> findByAppointmentId(Long appointmentId) {
        return jdbcTemplate.query("SELECT * FROM prescriptions WHERE appointment_id = ?", this::mapRow, appointmentId);
    }
}
