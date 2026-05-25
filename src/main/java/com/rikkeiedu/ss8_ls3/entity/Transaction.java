package com.rikkeiedu.ss8_ls3.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(
            strategy =
                    GenerationType.IDENTITY
    )
    private Long id;

    private String transactionCode;

    private Double amount;

    private String currency;

    private String type;

    public Long getId() {
        return id;
    }

    public void setTransactionCode(
            String transactionCode
    ) {
        this.transactionCode =
                transactionCode;
    }

    public void setAmount(
            Double amount
    ) {
        this.amount = amount;
    }

    public void setCurrency(
            String currency
    ) {
        this.currency =
                currency;
    }

    public void setType(
            String type
    ) {
        this.type = type;
    }
}