package com.pharmacy.inventory.controller;

import com.pharmacy.inventory.dto.ApiResponse;
import com.pharmacy.inventory.dto.MonthlySalesReportResponse;
import com.pharmacy.inventory.dto.SaleRequest;
import com.pharmacy.inventory.dto.SaleResponse;
import com.pharmacy.inventory.service.SaleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
@RequiredArgsConstructor
public class SaleController {

    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<ApiResponse<SaleResponse>> create(
            @Valid @RequestBody SaleRequest request,
            Authentication authentication) {
        SaleResponse response = saleService.create(request, authentication);
        return ResponseEntity.ok(ApiResponse.ok("Sale recorded", response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SaleResponse>>> findAll() {
        return ResponseEntity.ok(ApiResponse.ok(saleService.findAll()));
    }

    // e.g. GET /api/sales/reports/monthly?year=2026&month=7
    @GetMapping("/reports/monthly")
    public ResponseEntity<ApiResponse<MonthlySalesReportResponse>> monthlyReport(
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(ApiResponse.ok(saleService.monthlyReport(year, month)));
    }
}
