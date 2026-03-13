package com.assetmanagement.repository;

import com.assetmanagement.entity.MaintenanceRecord;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.MaintenanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MaintenanceRecordRepository extends JpaRepository<MaintenanceRecord, Long> {

    List<MaintenanceRecord> findByAsset(Asset asset);

    List<MaintenanceRecord> findByStatus(MaintenanceStatus status);

    List<MaintenanceRecord> findByScheduledDateBetween(LocalDate from, LocalDate to);
}

