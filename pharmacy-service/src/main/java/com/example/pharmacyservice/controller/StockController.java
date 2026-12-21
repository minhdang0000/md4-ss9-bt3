package com.example.pharmacyservice.controller;

import com.example.pharmacyservice.model.dto.StockCheckResponse;
import com.example.pharmacyservice.service.WarehouseClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class StockController {

    private final WarehouseClientService warehouseClientService;

    @GetMapping
    public StockCheckResponse checkStock(
            @RequestParam String code,
            @RequestParam(defaultValue = "1") int qty
    ) {
        return warehouseClientService.checkStock(code, qty);
    }
}
