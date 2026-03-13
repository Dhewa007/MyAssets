package com.assetmanagement.mapper;

import com.assetmanagement.dto.AssetCreateUpdateDto;
import com.assetmanagement.dto.AssetDto;
import com.assetmanagement.entity.Asset;
import com.assetmanagement.entity.AssetCategory;
import com.assetmanagement.entity.AssetStatus;
import com.assetmanagement.entity.Supplier;
import com.assetmanagement.entity.User;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-13T11:05:13+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.10 (Oracle Corporation)"
)
@Component
public class AssetMapperImpl implements AssetMapper {

    @Override
    public AssetDto toDto(Asset asset) {
        if ( asset == null ) {
            return null;
        }

        String categoryName = null;
        Long supplierId = null;
        String supplierName = null;
        Long assignedEmployeeId = null;
        String assignedEmployeeUsername = null;
        Long id = null;
        String name = null;
        String serialNumber = null;
        String assetTag = null;
        LocalDate purchaseDate = null;
        BigDecimal purchasePrice = null;
        String location = null;
        AssetStatus status = null;
        LocalDate warrantyExpiration = null;
        Set<String> tags = null;

        categoryName = assetCategoryName( asset );
        supplierId = assetSupplierId( asset );
        supplierName = assetSupplierName( asset );
        assignedEmployeeId = assetAssignedEmployeeId( asset );
        assignedEmployeeUsername = assetAssignedEmployeeUsername( asset );
        id = asset.getId();
        name = asset.getName();
        serialNumber = asset.getSerialNumber();
        assetTag = asset.getAssetTag();
        purchaseDate = asset.getPurchaseDate();
        purchasePrice = asset.getPurchasePrice();
        location = asset.getLocation();
        status = asset.getStatus();
        warrantyExpiration = asset.getWarrantyExpiration();
        Set<String> set = asset.getTags();
        if ( set != null ) {
            tags = new LinkedHashSet<String>( set );
        }

        AssetDto assetDto = new AssetDto( id, name, categoryName, serialNumber, assetTag, purchaseDate, purchasePrice, location, assignedEmployeeId, assignedEmployeeUsername, status, warrantyExpiration, supplierId, supplierName, tags );

        return assetDto;
    }

    @Override
    public Asset toEntity(AssetCreateUpdateDto dto) {
        if ( dto == null ) {
            return null;
        }

        Asset.AssetBuilder asset = Asset.builder();

        asset.name( dto.name() );
        asset.serialNumber( dto.serialNumber() );
        asset.assetTag( dto.assetTag() );
        asset.purchaseDate( dto.purchaseDate() );
        asset.purchasePrice( dto.purchasePrice() );
        asset.location( dto.location() );
        asset.status( dto.status() );
        asset.warrantyExpiration( dto.warrantyExpiration() );
        Set<String> set = dto.tags();
        if ( set != null ) {
            asset.tags( new LinkedHashSet<String>( set ) );
        }

        return asset.build();
    }

    @Override
    public void updateEntityFromDto(AssetCreateUpdateDto dto, Asset asset) {
        if ( dto == null ) {
            return;
        }

        asset.setName( dto.name() );
        asset.setSerialNumber( dto.serialNumber() );
        asset.setAssetTag( dto.assetTag() );
        asset.setPurchaseDate( dto.purchaseDate() );
        asset.setPurchasePrice( dto.purchasePrice() );
        asset.setLocation( dto.location() );
        asset.setStatus( dto.status() );
        asset.setWarrantyExpiration( dto.warrantyExpiration() );
        if ( asset.getTags() != null ) {
            Set<String> set = dto.tags();
            if ( set != null ) {
                asset.getTags().clear();
                asset.getTags().addAll( set );
            }
            else {
                asset.setTags( null );
            }
        }
        else {
            Set<String> set = dto.tags();
            if ( set != null ) {
                asset.setTags( new LinkedHashSet<String>( set ) );
            }
        }
    }

    private String assetCategoryName(Asset asset) {
        if ( asset == null ) {
            return null;
        }
        AssetCategory category = asset.getCategory();
        if ( category == null ) {
            return null;
        }
        String name = category.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long assetSupplierId(Asset asset) {
        if ( asset == null ) {
            return null;
        }
        Supplier supplier = asset.getSupplier();
        if ( supplier == null ) {
            return null;
        }
        Long id = supplier.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String assetSupplierName(Asset asset) {
        if ( asset == null ) {
            return null;
        }
        Supplier supplier = asset.getSupplier();
        if ( supplier == null ) {
            return null;
        }
        String name = supplier.getName();
        if ( name == null ) {
            return null;
        }
        return name;
    }

    private Long assetAssignedEmployeeId(Asset asset) {
        if ( asset == null ) {
            return null;
        }
        User assignedEmployee = asset.getAssignedEmployee();
        if ( assignedEmployee == null ) {
            return null;
        }
        Long id = assignedEmployee.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private String assetAssignedEmployeeUsername(Asset asset) {
        if ( asset == null ) {
            return null;
        }
        User assignedEmployee = asset.getAssignedEmployee();
        if ( assignedEmployee == null ) {
            return null;
        }
        String username = assignedEmployee.getUsername();
        if ( username == null ) {
            return null;
        }
        return username;
    }
}
