package com.assetmanagement.service;

import com.assetmanagement.dto.AuthRequestDto;
import com.assetmanagement.dto.AuthResponseDto;
import com.assetmanagement.dto.UserRegistrationDto;

public interface AuthService {

    AuthResponseDto login(AuthRequestDto request);

    void registerAdmin(UserRegistrationDto request);

    void registerManager(UserRegistrationDto request);

    void registerStaff(UserRegistrationDto request);
}

