package com.hms.billingService.repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import com.hms.billingService.model.Bill;

@Repository
public class BillRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Bill mapRow(ResultSet rs, int rowNum) throws SQLException {
        return new Bill.Builder()
                .billId(rs.getLong("bill_id"))
                .patientId(rs.getLong("patient_id"))
                .appointmentId(rs.getLong("appointment_id"))
                .amount(rs.getBigDecimal("amount"))
                .status(rs.getString("status"))
                .createdAt(rs.getTimestamp("created_at"))
                .build();
    }

    public int save(Bill bill) {
        return jdbcTemplate.update(
            "INSERT INTO bills (patient_id, appointment_id, amount, status) VALUES (?, ?, ?, ?)",
            bill.getPatientId(), bill.getAppointmentId(), bill.getAmount(), bill.getStatus());
    }

    public List<Bill> findAll() {
        return jdbcTemplate.query("SELECT * FROM bills", this::mapRow);
    }

    public Bill findById(Long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM bills WHERE bill_id = ?", this::mapRow, id);
    }

    public int updateStatus(Long id, String status) {
        return jdbcTemplate.update("UPDATE bills SET status = ? WHERE bill_id = ?", status, id);
    }
}
