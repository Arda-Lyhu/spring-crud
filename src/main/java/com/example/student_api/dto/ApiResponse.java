package com.example.student_api.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        int status,
        String message,
        T data,
        Object error,
        Instant timestamp
) {
    public static <T> ApiResponse<T> success(HttpStatus status, String message, T data) {
        return new ApiResponse<>(true, status.value(), message, data, null, Instant.now());
    }

    public static <T> ApiResponse<T> error(HttpStatus status, String message){
        return new ApiResponse<>(false, status.value(), message, null, null, Instant.now());
    }
    public static <T> ApiResponse<T> error(HttpStatus status, String message, Object error){
        return new ApiResponse<>(false, status.value(), message, null, error, Instant.now());
    }

}
