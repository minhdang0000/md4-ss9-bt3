package com.example.pharmacyservice.service;

import java.time.LocalDateTime;

import com.example.pharmacyservice.model.dto.BillRequest;
import com.example.pharmacyservice.model.dto.BillResponse;
import com.example.pharmacyservice.model.entity.Bill;
import com.example.pharmacyservice.repository.BillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BillService {

    private final BillRepository billRepository;

    @Value("${app.branch-name:Unknown}")
    private String branchName;

    public BillResponse createBill(BillRequest request, double vatRate) {
        double subtotal = request.getTotalMedicinePrice() != null ? request.getTotalMedicinePrice() : 0.0;
        double vatAmount = subtotal * (vatRate / 100.0);
        double totalAmount = subtotal + vatAmount;

        Bill saved = billRepository.save(
                Bill.builder()
                        .branchName(branchName)
                        .subtotal(subtotal)
                        .vatRate(vatRate)
                        .vatAmount(vatAmount)
                        .totalAmount(totalAmount)
                        .createdAt(LocalDateTime.now())
                        .build()
        );

        return BillResponse.builder()
                .subtotal(saved.getSubtotal())
                .vatRate(saved.getVatRate())
                .vatAmount(saved.getVatAmount())
                .totalAmount(saved.getTotalAmount())
                .build();
    }
}
