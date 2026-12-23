package com.example.student_api.dto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


public final class ResponseUtil {
    private ResponseUtil() {
    }

    public static <T> ResponseEntity<ApiResponse<T>> ok(String message, T data){
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, data));
    }

    public static <T> ResponseEntity<ApiResponse<T>> created(String message, T data){
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(HttpStatus.CREATED, message, data));
    }

    public static ResponseEntity<ApiResponse<Void>> deleted(String message){
        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, null));
    }

}
