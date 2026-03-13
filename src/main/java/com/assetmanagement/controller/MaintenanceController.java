package com.assetmanagement.controller;

import com.assetmanagement.dto.MaintenanceRequestDto;
import com.assetmanagement.service.MaintenanceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/maintenance")
@RequiredArgsConstructor
@Tag(name = "Maintenance")
public class MaintenanceController {

    private final MaintenanceService maintenanceService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER') or hasRole('STAFF')")
    @Operation(summary = "Log or update a maintenance record")
    public ResponseEntity<Void> logMaintenance(@Valid @RequestBody MaintenanceRequestDto request) {
        maintenanceService.logMaintenance(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

