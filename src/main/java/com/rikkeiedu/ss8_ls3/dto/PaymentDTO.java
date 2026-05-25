package com.rikkeiedu.ss8_ls3.dto;

import jakarta.validation.constraints.Positive;

public class PaymentDTO {

    @Positive
    private Double amount;

    private String currency;

    public Double getAmount() {
        return amount;
    }

    public void setAmount(
            Double amount
    ) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(
            String currency
    ) {
        this.currency =
                currency;
    }
}