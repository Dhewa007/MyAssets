package com.assetmanagement.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AssetAssignmentRequestDto(
        @NotNull Long assetId,
        @NotNull Long employeeId,
        @NotNull LocalDate assignedDate,
        String notes
) {
}

