package com.example.ecommerce.controller;

import com.example.ecommerce.dto.report.TopSellingProductResponse;
import com.example.ecommerce.service.ReportService;
import jakarta.validation.constraints.Min;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
@Validated
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/top-selling-products")
    public List<TopSellingProductResponse> getTopSellingProducts(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            @RequestParam(defaultValue = "5") @Min(value = 1, message = "limit must be greater than 0") int limit
    ) {
        return reportService.getTopSellingProducts(startDate, endDate, limit);
    }
}