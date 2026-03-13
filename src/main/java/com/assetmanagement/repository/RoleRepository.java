package com.assetmanagement.repository;

import com.assetmanagement.entity.Role;
import com.assetmanagement.entity.Role.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}

