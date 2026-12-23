package com.example.student_api.dto.Teacher;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TeacherPatchRequest(
        @Size(max = 50) String firstName,
        @Size(max = 50) String lastName,
        @Email
        String email,
        @Size(max = 20) String phone,
        LocalDate hireDate
) {

}
