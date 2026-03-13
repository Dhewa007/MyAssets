package com.assetmanagement.service;

import com.assetmanagement.dto.AssetCreateUpdateDto;
import com.assetmanagement.dto.AssetDto;
import com.assetmanagement.entity.AssetStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AssetService {

    AssetDto create(AssetCreateUpdateDto dto);

    AssetDto update(Long id, AssetCreateUpdateDto dto);

    void delete(Long id);

    AssetDto getById(Long id);

    Page<AssetDto> list(AssetStatus status, String categoryName, Pageable pageable);
}

