package com.example.pharmacyservice.controller;

import com.example.pharmacyservice.model.dto.BillRequest;
import com.example.pharmacyservice.model.dto.BillResponse;
import com.example.pharmacyservice.service.BillService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bill")
@RefreshScope
@RequiredArgsConstructor
public class BillController {

    private final BillService billService;

    @Value("${pharmacy.vat-rate:0}")
    private double vatRate;

    @PostMapping
    public BillResponse calculateBill(@RequestBody BillRequest request) {
        return billService.createBill(request, vatRate);
    }
}
