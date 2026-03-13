package com.assetmanagement.service.impl;

import com.assetmanagement.dto.AssetAssignmentRequestDto;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.AssetAssignment;
import com.assetmanagement.entity.AssetStatus;
import com.assetmanagement.entity.User;
import com.assetmanagement.exception.ResourceNotFoundException;
import com.assetmanagement.repository.AssetAssignmentRepository;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.UserRepository;
import com.assetmanagement.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

    private final AssetRepository assetRepository;
    private final UserRepository userRepository;
    private final AssetAssignmentRepository assignmentRepository;

    @Override
    @Transactional
    public void assignAsset(AssetAssignmentRequestDto request) {
        Asset asset = assetRepository.findById(request.assetId())
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + request.assetId()));
        User employee = userRepository.findById(request.employeeId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + request.employeeId()));

        asset.setAssignedEmployee(employee);
        asset.setStatus(AssetStatus.ACTIVE);

        AssetAssignment assignment = AssetAssignment.builder()
                .asset(asset)
                .employee(employee)
                .assignedDate(request.assignedDate())
                .notes(request.notes())
                .build();

        assignmentRepository.save(assignment);
        assetRepository.save(asset);
    }

    @Override
    @Transactional
    public void returnAsset(Long assetId) {
        Asset asset = assetRepository.findById(assetId)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + assetId));

        asset.setAssignedEmployee(null);
        asset.setStatus(AssetStatus.ACTIVE);

        assignmentRepository.findByAsset(asset).stream()
                .filter(a -> a.getReturnedDate() == null)
                .forEach(a -> a.setReturnedDate(LocalDate.now()));

        assetRepository.save(asset);
    }
}

