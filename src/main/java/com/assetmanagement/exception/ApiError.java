package com.assetmanagement.exception;

import org.springframework.http.HttpStatus;

import java.time.OffsetDateTime;
import java.util.List;

public record ApiError(
        OffsetDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        List<String> validationErrors
) {
    public static ApiError of(HttpStatus status, String message, String path, List<String> validationErrors) {
        return new ApiError(OffsetDateTime.now(), status.value(), status.getReasonPhrase(), message, path, validationErrors);
    }
}

