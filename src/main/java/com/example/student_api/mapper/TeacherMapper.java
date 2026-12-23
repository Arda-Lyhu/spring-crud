package com.example.student_api.mapper;

import com.example.student_api.dto.Teacher.TeacherPatchRequest;
import com.example.student_api.dto.Teacher.TeacherRequest;
import com.example.student_api.dto.Teacher.TeacherResponse;
import com.example.student_api.entity.Teacher;
import org.springframework.stereotype.Component;

@Component
public class TeacherMapper {
    public Teacher toEntity(TeacherRequest request){
        Teacher teacher = new Teacher();
        teacher.setFirstName(request.firstName());
        teacher.setLastName(request.lastName());
        teacher.setEmail(request.email());
        teacher.setPhone(request.phone());
        teacher.setHireDate(request.hireDate());
        return teacher;
    }

    public TeacherResponse toResponse(Teacher request){
        return new TeacherResponse(
                request.getId(),
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getPhone(),
                request.getHireDate(),
                request.getDepartment() != null ? request.getDepartment().getName() : null
        );
    }

    public void updateEntity(Teacher teacher, TeacherPatchRequest request){
        if (request.firstName() != null) teacher.setFirstName(request.firstName());
        if (request.lastName() != null)  teacher.setLastName(request.lastName());
        if (request.email() != null)     teacher.setEmail(request.email());
        if (request.phone() != null)     teacher.setPhone(request.phone());
        if (request.hireDate() != null)  teacher.setHireDate(request.hireDate());
    }
}
