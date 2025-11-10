package com.hms.billingService.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hms.billingService.model.Bill;
import com.hms.billingService.repository.BillRepository;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public Bill createBill(Bill bill) {
        Bill newBill = new Bill.Builder()
                .patientId(bill.getPatientId())
                .appointmentId(bill.getAppointmentId())
                .amount(bill.getAmount())
                .status(bill.getStatus() != null ? bill.getStatus() : "OPEN")
                .build();

        billRepository.save(newBill);
        return newBill;
    }

    public List<Bill> getAllBills() {
        return billRepository.findAll();
    }

    public Bill getBillById(Long id) {
        return billRepository.findById(id);
    }

    public int updateStatus(Long id, String status) {
        return billRepository.updateStatus(id, status);
    }
}

