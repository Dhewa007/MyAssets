package com.assetmanagement.dto;

import com.assetmanagement.entity.AssetStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record AssetDto(
        Long id,
        String name,
        String categoryName,
        String serialNumber,
        String assetTag,
        LocalDate purchaseDate,
        BigDecimal purchasePrice,
        String location,
        Long assignedEmployeeId,
        String assignedEmployeeUsername,
        AssetStatus status,
        LocalDate warrantyExpiration,
        Long supplierId,
        String supplierName,
        Set<String> tags
) {
}

