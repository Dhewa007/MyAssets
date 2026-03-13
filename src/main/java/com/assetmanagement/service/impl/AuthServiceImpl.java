package com.assetmanagement.service.impl;

import com.assetmanagement.dto.AuthRequestDto;
import com.assetmanagement.dto.AuthResponseDto;
import com.assetmanagement.dto.UserRegistrationDto;
import com.assetmanagement.entity.Role;
import com.assetmanagement.entity.Role.RoleName;
import com.assetmanagement.entity.User;
import com.assetmanagement.exception.BadRequestException;
import com.assetmanagement.repository.RoleRepository;
import com.assetmanagement.repository.UserRepository;
import com.assetmanagement.security.JwtTokenProvider;
import com.assetmanagement.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponseDto login(AuthRequestDto request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );
        String token = jwtTokenProvider.generateToken(authentication);
        return AuthResponseDto.bearer(token);
    }

    @Override
    @Transactional
    public void registerAdmin(UserRegistrationDto request) {
        registerUserWithRole(request, RoleName.ROLE_ADMIN);
    }

    @Override
    @Transactional
    public void registerManager(UserRegistrationDto request) {
        registerUserWithRole(request, RoleName.ROLE_MANAGER);
    }

    @Override
    @Transactional
    public void registerStaff(UserRegistrationDto request) {
        registerUserWithRole(request, RoleName.ROLE_STAFF);
    }

    private void registerUserWithRole(UserRegistrationDto request, RoleName roleName) {
        if (userRepository.existsByUsername(request.username())) {
            throw new BadRequestException("Username already exists");
        }
        if (userRepository.existsByEmail(request.email())) {
            throw new BadRequestException("Email already exists");
        }

        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new IllegalStateException("Role not configured: " + roleName));

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .enabled(true)
                .roles(Set.of(role))
                .build();

        userRepository.save(user);
    }
}

