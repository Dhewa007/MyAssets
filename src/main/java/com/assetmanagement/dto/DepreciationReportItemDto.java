package com.assetmanagement.dto;

import java.math.BigDecimal;

public record DepreciationReportItemDto(
        Long assetId,
        String assetName,
        BigDecimal purchasePrice,
        BigDecimal accumulatedDepreciation,
        BigDecimal netBookValue
) {
}

