package com.rikkeiedu.ss8_ls3.dto;

import jakarta.validation.constraints.*;

public class RefundDTO {

    @Pattern(
            regexp = "^[A-Za-z0-9]+$",

            message =
                    "Transaction code không hợp lệ"
    )
    private String transactionCode;

    @Positive
    private Double amount;

    public String getTransactionCode() {
        return transactionCode;
    }

    public void setTransactionCode(
            String transactionCode
    ) {
        this.transactionCode =
                transactionCode;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(
            Double amount
    ) {
        this.amount = amount;
    }
}