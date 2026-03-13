package com.assetmanagement.service.impl;

import com.assetmanagement.dto.DepreciationReportItemDto;
import com.assetmanagement.dto.ReportRequestDto;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final AssetRepository assetRepository;

    @Override
    @Transactional(readOnly = true)
    public List<DepreciationReportItemDto> depreciationReport(ReportRequestDto request) {
        LocalDate from = request.fromDate() != null ? request.fromDate() : LocalDate.now().minusYears(5);
        LocalDate to = request.toDate() != null ? request.toDate() : LocalDate.now();

        return assetRepository.findAll().stream()
                .map(asset -> mapToDepreciationDto(asset, from, to))
                .toList();
    }

    private DepreciationReportItemDto mapToDepreciationDto(Asset asset, LocalDate from, LocalDate to) {
        if (asset.getPurchaseDate() == null || asset.getPurchasePrice() == null) {
            return new DepreciationReportItemDto(
                    asset.getId(),
                    asset.getName(),
                    asset.getPurchasePrice(),
                    BigDecimal.ZERO,
                    asset.getPurchasePrice()
            );
        }

        long usefulLifeYears = 5;
        BigDecimal annualDepreciation = asset.getPurchasePrice()
                .divide(BigDecimal.valueOf(usefulLifeYears), BigDecimal.ROUND_HALF_UP);

        long yearsBetween = Math.max(0, ChronoUnit.YEARS.between(asset.getPurchaseDate(), to));
        yearsBetween = Math.min(yearsBetween, usefulLifeYears);

        BigDecimal accumulated = annualDepreciation.multiply(BigDecimal.valueOf(yearsBetween));
        if (accumulated.compareTo(asset.getPurchasePrice()) > 0) {
            accumulated = asset.getPurchasePrice();
        }

        BigDecimal netBookValue = asset.getPurchasePrice().subtract(accumulated);

        return new DepreciationReportItemDto(
                asset.getId(),
                asset.getName(),
                asset.getPurchasePrice(),
                accumulated,
                netBookValue
        );
    }
}

