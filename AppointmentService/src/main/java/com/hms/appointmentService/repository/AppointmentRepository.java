package com.hms.appointmentService.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;



import com.hms.appointmentService.model.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.*;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public class AppointmentRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private static class AppointmentRowMapper implements RowMapper<Appointment> {
        @Override
        public Appointment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Appointment.Builder builder = new Appointment.Builder()
                    .appointmentId(rs.getLong("appointment_id"))
                    .patientId(rs.getLong("patient_id"))
                    .doctorId(rs.getLong("doctor_id"))
                    .department(rs.getString("department"))
                    .slotStart(rs.getTimestamp("slot_start").toLocalDateTime())
                    .slotEnd(rs.getTimestamp("slot_end").toLocalDateTime())
                    .status(rs.getString("status"))
                    .createdAt(rs.getTimestamp("created_at").toLocalDateTime());

            try {
                builder.rescheduleCount(rs.getInt("reschedule_count"));
            } catch (SQLException ignored) {
                // if column doesn't exist yet
            }

            return builder.build();
        }
    }

    // ✅ Fetch all appointments
    public List<Appointment> findAll() {
        return jdbcTemplate.query("SELECT * FROM appointments", new AppointmentRowMapper());
    }

    // ✅ Find by ID
    public Optional<Appointment> findById(Long id) {
        List<Appointment> list = jdbcTemplate.query("SELECT * FROM appointments WHERE appointment_id = ?", new AppointmentRowMapper(), id);
        return list.stream().findFirst();
    }

    // ✅ Save new appointment
    public int save(Appointment appointment) {
        String sql = "INSERT INTO appointments (patient_id, doctor_id, department, slot_start, slot_end, status, created_at, reschedule_count) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                appointment.getPatientId(),
                appointment.getDoctorId(),
                appointment.getDepartment(),
                Timestamp.valueOf(appointment.getSlotStart()),
                Timestamp.valueOf(appointment.getSlotEnd()),
                appointment.getStatus(),
                Timestamp.valueOf(appointment.getCreatedAt() != null ? appointment.getCreatedAt() : LocalDateTime.now()),
                appointment.getRescheduleCount() != null ? appointment.getRescheduleCount() : 0
        );
    }

    // ✅ Update status (cancel, complete, etc.)
    public int updateStatus(Long id, String status) {
        String sql = "UPDATE appointments SET status = ? WHERE appointment_id = ?";
        return jdbcTemplate.update(sql, status, id);
    }

    // ✅ Update slot time and increment reschedule count
    public int updateSlotAndRescheduleCount(Long id, LocalDateTime newStart, LocalDateTime newEnd) {
        String sql = "UPDATE appointments SET slot_start = ?, slot_end = ?, reschedule_count = reschedule_count + 1 WHERE appointment_id = ?";
        return jdbcTemplate.update(sql, Timestamp.valueOf(newStart), Timestamp.valueOf(newEnd), id);
    }

    // ✅ Check overlap for doctor
    public boolean existsByDoctorIdAndSlotOverlap(Long doctorId, LocalDateTime start, LocalDateTime end) {
        String sql = """
                SELECT COUNT(*) FROM appointments
                WHERE doctor_id = ? AND status = 'SCHEDULED'
                AND (slot_start < ? AND slot_end > ?)
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, doctorId, Timestamp.valueOf(end), Timestamp.valueOf(start));
        return count != null && count > 0;
    }

    // ✅ Check overlap for patient
    public boolean existsByPatientIdAndSlotOverlap(Long patientId, LocalDateTime start, LocalDateTime end) {
        String sql = """
                SELECT COUNT(*) FROM appointments
                WHERE patient_id = ? AND status = 'SCHEDULED'
                AND (slot_start < ? AND slot_end > ?)
                """;
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, patientId, Timestamp.valueOf(end), Timestamp.valueOf(start));
        return count != null && count > 0;
    }

    // ✅ Update reschedule count directly (optional)
    public int updateRescheduleCount(Long id, int count) {
        String sql = "UPDATE appointments SET reschedule_count = ? WHERE appointment_id = ?";
        return jdbcTemplate.update(sql, count, id);
    }
}


