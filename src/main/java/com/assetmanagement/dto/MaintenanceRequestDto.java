package com.assetmanagement.dto;

import com.assetmanagement.entity.MaintenanceStatus;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record MaintenanceRequestDto(
        @NotNull Long assetId,
        @NotNull LocalDate requestDate,
        LocalDate scheduledDate,
        LocalDate completedDate,
        MaintenanceStatus status,
        String serviceProvider,
        String description,
        BigDecimal cost
) {
}

