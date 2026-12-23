package com.example.student_api.dto.Teacher;

import java.time.LocalDate;

public record TeacherResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phone,
        LocalDate hireDate,
        String departmentName
) { }
