package com.assetmanagement.dto;

public record AuthResponseDto(
        String accessToken,
        String tokenType
) {
    public static AuthResponseDto bearer(String token) {
        return new AuthResponseDto(token, "Bearer");
    }
}

