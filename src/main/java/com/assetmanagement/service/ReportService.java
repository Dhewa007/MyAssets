package com.assetmanagement.service;

import com.assetmanagement.dto.DepreciationReportItemDto;
import com.assetmanagement.dto.ReportRequestDto;

import java.util.List;

public interface ReportService {

    List<DepreciationReportItemDto> depreciationReport(ReportRequestDto request);
}

