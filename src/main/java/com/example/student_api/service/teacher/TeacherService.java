package com.example.student_api.service.teacher;

import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.Teacher.TeacherPatchRequest;
import com.example.student_api.dto.Teacher.TeacherRequest;
import com.example.student_api.dto.Teacher.TeacherResponse;
import org.springframework.data.domain.Pageable;

public interface TeacherService {
    PageResponse<TeacherResponse> getAll(Pageable pageable);
    TeacherResponse getById(long id);
    TeacherResponse create(TeacherRequest request);
    TeacherResponse update(long id, TeacherPatchRequest request);
    void delete(long id);
}
