package com.assetmanagement.controller;

import com.assetmanagement.dto.AuthRequestDto;
import com.assetmanagement.dto.AuthResponseDto;
import com.assetmanagement.dto.UserRegistrationDto;
import com.assetmanagement.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login and obtain JWT token")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody AuthRequestDto request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register/admin")
    @Operation(summary = "Register a new admin user")
    public ResponseEntity<Void> registerAdmin(@Valid @RequestBody UserRegistrationDto request) {
        authService.registerAdmin(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/register/manager")
    @Operation(summary = "Register a new manager user")
    public ResponseEntity<Void> registerManager(@Valid @RequestBody UserRegistrationDto request) {
        authService.registerManager(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/register/staff")
    @Operation(summary = "Register a new staff user")
    public ResponseEntity<Void> registerStaff(@Valid @RequestBody UserRegistrationDto request) {
        authService.registerStaff(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}

