package com.assetmanagement.dto;

import java.time.LocalDate;

public record ReportRequestDto(
        LocalDate fromDate,
        LocalDate toDate
) {
}

