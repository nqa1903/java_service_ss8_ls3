package com.rikkeiedu.ss8_ls3.service;

import com.rikkeiedu.ss8_ls3.annotation.*;

import com.rikkeiedu.ss8_ls3.dto.*;

import com.rikkeiedu.ss8_ls3.entity.Transaction;

import com.rikkeiedu.ss8_ls3.repository.TransactionRepository;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final
    TransactionRepository repo;

    public PaymentService(
            TransactionRepository repo
    ) {

        this.repo = repo;
    }

    public String
    processDomesticPayment(
            PaymentDTO dto
    ) {

        Transaction t =
                new Transaction();

        t.setAmount(
                dto.getAmount()
        );

        t.setCurrency(
                dto.getCurrency()
        );

        t.setType(
                "DOMESTIC"
        );

        repo.save(t);

        return "Thanh toán nội địa";
    }

    @RequireOtp
    public String
    processInternationalPayment(
            PaymentDTO dto
    ) {

        Transaction t =
                new Transaction();

        t.setAmount(
                dto.getAmount()
        );

        t.setCurrency(
                dto.getCurrency()
        );

        t.setType(
                "INTERNATIONAL"
        );

        repo.save(t);

        return "Thanh toán quốc tế";
    }

    @RequireManagerApproval
    public String processRefund(
            RefundDTO dto
    ) {

        Transaction t =
                new Transaction();

        t.setTransactionCode(
                dto.getTransactionCode()
        );

        t.setAmount(
                dto.getAmount()
        );

        t.setType(
                "REFUND"
        );

        repo.save(t);

        return "Hoàn tiền";
    }
}