package com.assetmanagement.controller;

import com.assetmanagement.dto.AssetCreateUpdateDto;
import com.assetmanagement.dto.AssetDto;
import com.assetmanagement.dto.AssetAssignmentRequestDto;
import com.assetmanagement.entity.AssetStatus;
import com.assetmanagement.service.AssetService;
import com.assetmanagement.service.AssignmentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/assets")
@RequiredArgsConstructor
@Tag(name = "Assets")
public class AssetController {

    private final AssetService assetService;
    private final AssignmentService assignmentService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Create a new asset")
    public ResponseEntity<AssetDto> create(@Valid @RequestBody AssetCreateUpdateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assetService.create(dto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Update an asset")
    public ResponseEntity<AssetDto> update(@PathVariable Long id, @Valid @RequestBody AssetCreateUpdateDto dto) {
        return ResponseEntity.ok(assetService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Delete an asset")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        assetService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(summary = "List assets with optional filters")
    public ResponseEntity<Page<AssetDto>> list(
            @RequestParam(value = "status", required = false) AssetStatus status,
            @RequestParam(value = "category", required = false) String category,
            Pageable pageable
    ) {
        return ResponseEntity.ok(assetService.list(status, category, pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get asset by id")
    public ResponseEntity<AssetDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(assetService.getById(id));
    }

    @PostMapping("/{id}/assign")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Assign asset to employee")
    public ResponseEntity<Void> assign(@PathVariable Long id, @Valid @RequestBody AssetAssignmentRequestDto request) {
        assignmentService.assignAsset(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/{id}/return")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
    @Operation(summary = "Return asset from employee")
    public ResponseEntity<Void> returnAsset(@PathVariable Long id) {
        assignmentService.returnAsset(id);
        return ResponseEntity.ok().build();
    }
}

