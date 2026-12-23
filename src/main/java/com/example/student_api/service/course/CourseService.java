package com.example.student_api.service.course;

import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.course.CourseRequest;
import com.example.student_api.dto.course.CourseResponse;
import org.springframework.data.domain.Pageable;

public interface CourseService {
    PageResponse<CourseResponse> getAll(Pageable pageable);
    CourseResponse getById(long id);
    CourseResponse create(CourseRequest request);
    void delete(long id);
    CourseResponse update(long id, CourseRequest request);
}
