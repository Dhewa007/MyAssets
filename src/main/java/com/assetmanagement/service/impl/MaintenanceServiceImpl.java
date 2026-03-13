package com.assetmanagement.service.impl;

import com.assetmanagement.dto.MaintenanceRequestDto;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.MaintenanceRecord;
import com.assetmanagement.entity.MaintenanceStatus;
import com.assetmanagement.exception.ResourceNotFoundException;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.MaintenanceRecordRepository;
import com.assetmanagement.service.MaintenanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements MaintenanceService {

    private final AssetRepository assetRepository;
    private final MaintenanceRecordRepository maintenanceRecordRepository;

    @Override
    @Transactional
    public void logMaintenance(MaintenanceRequestDto request) {
        Asset asset = assetRepository.findById(request.assetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + request.assetId()));

        MaintenanceStatus status = request.status() != null ? request.status() : MaintenanceStatus.OPEN;

        MaintenanceRecord record = MaintenanceRecord.builder()
                .asset(asset)
                .requestDate(request.requestDate())
                .scheduledDate(request.scheduledDate())
                .completedDate(request.completedDate())
                .status(status)
                .serviceProvider(request.serviceProvider())
                .description(request.description())
                .cost(request.cost())
                .build();

        maintenanceRecordRepository.save(record);
    }
}

