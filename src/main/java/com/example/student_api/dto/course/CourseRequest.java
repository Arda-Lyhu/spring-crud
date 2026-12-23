package com.example.student_api.dto.course;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CourseRequest(
        @NotBlank String name,
        @NotBlank @Size(max = 20) String code,
        @NotNull @Min(1) @Max(10) Integer credits,
        @NotNull @DecimalMin("0.0") BigDecimal price,
        @NotBlank String description,
        @NotBlank String level
) { }
