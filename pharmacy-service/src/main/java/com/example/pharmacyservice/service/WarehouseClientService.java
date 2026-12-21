package com.example.pharmacyservice.service;

import com.example.pharmacyservice.model.dto.StockCheckResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@Slf4j
public class WarehouseClientService {

    private final RestClient restClient;

    @Value("${app.warehouse-url:http://localhost:8082}")
    private String warehouseUrl;

    public WarehouseClientService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkStockFallback")
    public StockCheckResponse checkStock(String medicineCode, int quantity) {
        StockCheckResponse response = restClient.get()
                .uri(warehouseUrl + "/api/v1/stock?code={code}&qty={qty}", medicineCode, quantity)
                .retrieve()
                .body(StockCheckResponse.class);

        if (response == null) {
            throw new IllegalStateException("Empty response from warehouse-service");
        }
        response.setSource("WAREHOUSE_SERVICE");
        return response;
    }

    public StockCheckResponse checkStockFallback(String medicineCode, int quantity, Throwable ex) {
        log.warn("warehouseCB fallback for medicine={}, qty={}, reason={}", medicineCode, quantity, ex.getMessage());
        return StockCheckResponse.builder()
                .medicineCode(medicineCode)
                .requestedQty(quantity)
                .available(false)
                .source("FALLBACK_CACHE")
                .message("Kho tong tam ngung hoac cham, kich hoat ngat mach (Fail-fast)")
                .build();
    }
}
