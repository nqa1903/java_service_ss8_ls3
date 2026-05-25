package com.rikkeiedu.ss8_ls3.controller;

import com.rikkeiedu.ss8_ls3.dto.*;

import com.rikkeiedu.ss8_ls3.service.PaymentService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping(
        "/api/payments"
)

public class PaymentController {

    private final
    PaymentService service;

    public PaymentController(
            PaymentService service
    ) {

        this.service =
                service;
    }

    @PostMapping(
            "/domestic"
    )
    public String domestic(

            @Valid
            @RequestBody
            PaymentDTO dto
    ) {

        return service
                .processDomesticPayment(
                        dto
                );
    }

    @PostMapping(
            "/international"
    )
    public String international(

            @Valid

            @RequestBody
            PaymentDTO dto
    ) {

        return service
                .processInternationalPayment(
                        dto
                );
    }

    @PostMapping(
            "/refund"
    )
    public String refund(

            @Valid

            @RequestBody
            RefundDTO dto
    ) {

        return service
                .processRefund(
                        dto
                );
    }
}