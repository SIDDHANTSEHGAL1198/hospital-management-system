package com.hms.billingService.dto;

import java.math.BigDecimal;

public class PaymentRequest {
    private Long billId;
    private BigDecimal amount;
    private String currency;
    private String idempotencyKey; // important for idempotent payments

    public PaymentRequest() {}

    public Long getBillId() { return billId; }
    public void setBillId(Long billId) { this.billId = billId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public String getIdempotencyKey() { return idempotencyKey; }
    public void setIdempotencyKey(String idempotencyKey) { this.idempotencyKey = idempotencyKey; }
}

