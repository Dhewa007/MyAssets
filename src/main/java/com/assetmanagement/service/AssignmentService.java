package com.assetmanagement.service;

import com.assetmanagement.dto.AssetAssignmentRequestDto;

public interface AssignmentService {

    void assignAsset(AssetAssignmentRequestDto request);

    void returnAsset(Long assetId);
}

