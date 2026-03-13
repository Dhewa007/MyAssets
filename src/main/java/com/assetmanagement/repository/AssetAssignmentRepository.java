package com.assetmanagement.repository;

import com.assetmanagement.entity.AssetAssignment;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetAssignmentRepository extends JpaRepository<AssetAssignment, Long> {

    List<AssetAssignment> findByAsset(Asset asset);

    List<AssetAssignment> findByEmployee(User employee);
}

