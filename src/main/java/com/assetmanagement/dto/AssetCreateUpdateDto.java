package com.assetmanagement.dto;

import com.assetmanagement.entity.AssetStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

public record AssetCreateUpdateDto(
        @NotBlank String name,
        @NotBlank String categoryName,
        @NotBlank String serialNumber,
        String assetTag,
        @NotNull LocalDate purchaseDate,
        @NotNull BigDecimal purchasePrice,
        String location,
        Long assignedEmployeeId,
        @NotNull AssetStatus status,
        LocalDate warrantyExpiration,
        Long supplierId,
        Set<String> tags
) {
}

