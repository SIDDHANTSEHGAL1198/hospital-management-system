package com.hms.billingService.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.hms.billingService.model.Bill;
import com.hms.billingService.service.BillService;

@RestController
@RequestMapping("/v1/bills")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        return billService.createBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        return billService.getBillById(id);
    }

    @PutMapping("/{id}/status/{status}")
    public String updateStatus(@PathVariable Long id, @PathVariable String status) {
        int rows = billService.updateStatus(id, status.toUpperCase());
        return rows > 0 ? "Status updated successfully" : "Bill not found";
    }
}

