package com.example.student_api.controller;

import com.example.student_api.dto.*;
import com.example.student_api.dto.course.CourseRequest;
import com.example.student_api.dto.course.CourseResponse;
import com.example.student_api.service.course.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;



@RequiredArgsConstructor
@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    @GetMapping
       public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getAllCourses(@ParameterObject Pageable pageable) {
        var courses = courseService.getAll(pageable);
        return ResponseUtil.ok("Courses retrieved successfully", courses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> getCourseById(@PathVariable long id){
        var course = courseService.getById(id);
        return ResponseUtil.ok("Course retrieved successfully", course);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CourseResponse>> createCourse( @Valid @RequestBody CourseRequest request){
        var course = courseService.create(request);
        return ResponseUtil.created("Course created successfully", course);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CourseResponse>> updateCourse(@PathVariable long id, @Valid @RequestBody CourseRequest request){
        var course = courseService.update(id, request);
        return ResponseUtil.ok("Course updated successfully", course);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable long id){
        courseService.delete(id);
        return ResponseUtil.deleted("Course deleted successfully");
    }
}
