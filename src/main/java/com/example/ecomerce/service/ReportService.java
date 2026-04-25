package com.example.ecommerce.service;

import com.example.ecommerce.dto.report.TopSellingProductResponse;
import com.example.ecommerce.repository.ReportRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {

    private final ReportRepository reportRepository;

    public ReportService(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }

    public List<TopSellingProductResponse> getTopSellingProducts(LocalDate startDate, LocalDate endDate, int limit) {
        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("endDate must be greater than or equal to startDate");
        }

        if (limit < 1) {
            throw new IllegalArgumentException("limit must be greater than 0");
        }

        return reportRepository.findTopSellingProducts(startDate, endDate, limit);
    }
}