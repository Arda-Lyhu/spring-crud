package com.example.student_api.dto.course;

import java.math.BigDecimal;

public record CourseResponse(
        Long id,
        String name,
        String code,
        String description,
        Integer credits,
        BigDecimal price,
        String level,
        Boolean active,
        String departmentName,
        String teacherName
){}

