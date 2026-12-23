package com.example.student_api.dto.user;

public record AuthResponse(
        long id,
        String username,
        String password
) {
}
