package com.assetmanagement.repository;

import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.AssetStatus;
import com.assetmanagement.entity.AssetCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssetRepository extends JpaRepository<Asset, Long> {

    Page<Asset> findByStatus(AssetStatus status, Pageable pageable);

    Page<Asset> findByCategory(AssetCategory category, Pageable pageable);

    boolean existsBySerialNumber(String serialNumber);
}

