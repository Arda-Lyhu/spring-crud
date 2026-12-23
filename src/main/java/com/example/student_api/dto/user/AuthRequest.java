package com.example.student_api.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRequest(
        @NotBlank String username,
        @NotBlank @Size(min = 8, max = 72) String password
) {
}
