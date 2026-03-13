package com.assetmanagement.util;

import com.assetmanagement.entity.*;
import com.assetmanagement.entity.Role.RoleName;
import com.assetmanagement.repository.AssetCategoryRepository;
import com.assetmanagement.repository.AssetRepository;
import com.assetmanagement.repository.RoleRepository;
import com.assetmanagement.repository.SupplierRepository;
import com.assetmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

@Component
@RequiredArgsConstructor
@Profile("!prod")
public class DataInitializer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final AssetCategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;
    private final AssetRepository assetRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        initRoles();
        initUsers();
        initSampleData();
    }

    private void initRoles() {
        for (RoleName name : RoleName.values()) {
            roleRepository.findByName(name).orElseGet(() -> {
                log.info("Creating role {}", name);
                return roleRepository.save(Role.builder().name(name).build());
            });
        }
    }

    private void initUsers() {
        if (userRepository.existsByUsername("admin")) {
            return;
        }
        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN).orElseThrow();
        Role managerRole = roleRepository.findByName(RoleName.ROLE_MANAGER).orElseThrow();
        Role staffRole = roleRepository.findByName(RoleName.ROLE_STAFF).orElseThrow();

        User admin = User.builder()
                .username("admin")
                .email("admin@example.com")
                .password(passwordEncoder.encode("admin123"))
                .enabled(true)
                .roles(Set.of(adminRole))
                .build();

        User manager = User.builder()
                .username("manager")
                .email("manager@example.com")
                .password(passwordEncoder.encode("manager123"))
                .enabled(true)
                .roles(Set.of(managerRole))
                .build();

        User staff = User.builder()
                .username("staff")
                .email("staff@example.com")
                .password(passwordEncoder.encode("staff123"))
                .enabled(true)
                .roles(Set.of(staffRole))
                .build();

        userRepository.save(admin);
        userRepository.save(manager);
        userRepository.save(staff);
    }

    private void initSampleData() {
        if (assetRepository.count() > 0) {
            return;
        }

        AssetCategory laptops = categoryRepository.save(
                AssetCategory.builder().name("Laptops").description("Company laptops").build());
        AssetCategory monitors = categoryRepository.save(
                AssetCategory.builder().name("Monitors").description("External monitors").build());

        Supplier supplier = supplierRepository.save(Supplier.builder()
                .name("Tech Supplies Inc.")
                .contactPerson("John Doe")
                .email("support@techsupplies.com")
                .phone("+1-555-1234")
                .address("123 Main St, City")
                .build());

        User staff = userRepository.findByUsername("staff").orElseThrow();

        Asset laptop = Asset.builder()
                .name("Dell XPS 15")
                .category(laptops)
                .serialNumber("XPS-15-0001")
                .assetTag("AST-0001")
                .purchaseDate(LocalDate.now().minusYears(1))
                .purchasePrice(new BigDecimal("1800.00"))
                .location("HQ - IT Storage")
                .assignedEmployee(staff)
                .status(AssetStatus.ACTIVE)
                .warrantyExpiration(LocalDate.now().plusYears(2))
                .supplier(supplier)
                .tags(Set.of("laptop", "high-priority"))
                .build();

        Asset monitor = Asset.builder()
                .name("Dell UltraSharp 27")
                .category(monitors)
                .serialNumber("MON-27-0001")
                .assetTag("AST-0002")
                .purchaseDate(LocalDate.now().minusMonths(6))
                .purchasePrice(new BigDecimal("450.00"))
                .location("HQ - Open Space")
                .status(AssetStatus.ACTIVE)
                .warrantyExpiration(LocalDate.now().plusYears(3))
                .supplier(supplier)
                .tags(Set.of("monitor", "4k"))
                .build();

        assetRepository.save(laptop);
        assetRepository.save(monitor);
    }
}

