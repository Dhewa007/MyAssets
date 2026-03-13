package com.assetmanagement.controller;

import com.assetmanagement.dto.DepreciationReportItemDto;
import com.assetmanagement.dto.ReportRequestDto;
import com.assetmanagement.service.ReportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
@Tag(name = "Reports")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/assets/depreciation")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Get depreciation report for assets")
    public ResponseEntity<List<DepreciationReportItemDto>> depreciation(@Valid @RequestBody ReportRequestDto request) {
        return ResponseEntity.ok(reportService.depreciationReport(request));
    }
}

