package com.assetmanagement.service.impl;

import com.assetmanagement.dto.AssetCreateUpdateDto;
import com.assetmanagement.dto.AssetDto;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.AssetCategory;
import com.assetmanagement.entity.AssetStatus;
import com.assetmanagement.entity.Supplier;
import com.assetmanagement.entity.User;
import com.assetmanagement.exception.BadRequestException;
import com.assetmanagement.exception.ResourceNotFoundException;
import com.assetmanagement.mapper.AssetMapper;
import com.assetmanagement.repository.AssetCategoryRepository;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.SupplierRepository;
import com.assetmanagement.repository.UserRepository;
import com.assetmanagement.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AssetServiceImpl implements AssetService {

    private final AssetRepository assetRepository;
    private final AssetCategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final UserRepository userRepository;
    private final AssetMapper assetMapper;

    @Override
    @Transactional
    public AssetDto create(AssetCreateUpdateDto dto) {
        if (assetRepository.existsBySerialNumber(dto.serialNumber())) {
            throw new BadRequestException("Asset with serial number already exists");
        }
        Asset asset = assetMapper.toEntity(dto);
        applyRelations(asset, dto);
        asset.setStatus(dto.status());
        return assetMapper.toDto(assetRepository.save(asset));
    }

    @Override
    @Transactional
    public AssetDto update(Long id, AssetCreateUpdateDto dto) {
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + id));
        assetMapper.updateEntityFromDto(dto, asset);
        applyRelations(asset, dto);
        asset.setStatus(dto.status());
        return assetMapper.toDto(assetRepository.save(asset));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!assetRepository.existsById(id)) {
            throw new ResourceNotFoundException("Asset not found with id " + id);
        }
        assetRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public AssetDto getById(Long id) {
        Asset asset = assetRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset not found with id " + id));
        return assetMapper.toDto(asset);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AssetDto> list(AssetStatus status, String categoryName, Pageable pageable) {
        if (status != null) {
            return assetRepository.findByStatus(status, pageable).map(assetMapper::toDto);
        }
        if (categoryName != null) {
            AssetCategory category = categoryRepository.findByName(categoryName)
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + categoryName));
            return assetRepository.findByCategory(category, pageable).map(assetMapper::toDto);
        }
        return assetRepository.findAll(pageable).map(assetMapper::toDto);
    }

    private void applyRelations(Asset asset, AssetCreateUpdateDto dto) {
        AssetCategory category = categoryRepository.findByName(dto.categoryName())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + dto.categoryName()));
        asset.setCategory(category);

        if (dto.supplierId() != null) {
            Supplier supplier = supplierRepository.findById(dto.supplierId())
                    .orElseThrow(() -> new ResourceNotFoundException("Supplier not found with id " + dto.supplierId()));
            asset.setSupplier(supplier);
        } else {
            asset.setSupplier(null);
        }

        if (dto.assignedEmployeeId() != null) {
            User employee = userRepository.findById(dto.assignedEmployeeId())
                    .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.assignedEmployeeId()));
            asset.setAssignedEmployee(employee);
        } else {
            asset.setAssignedEmployee(null);
        }
    }
}

