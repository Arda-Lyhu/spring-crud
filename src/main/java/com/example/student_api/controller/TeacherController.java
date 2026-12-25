package com.example.student_api.controller;

import com.example.student_api.dto.ApiResponse;
import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.ResponseUtil;
import com.example.student_api.dto.Teacher.TeacherPatchRequest;
import com.example.student_api.dto.Teacher.TeacherRequest;
import com.example.student_api.dto.Teacher.TeacherResponse;
import com.example.student_api.service.teacher.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService teacherService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<TeacherResponse>>> getAllTeacher(@ParameterObject Pageable pageable) {
        var teachers = teacherService.getAll(pageable);
        return ResponseUtil.ok("Teacher retrieved successfully", teachers);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> getTeacherById(@PathVariable long id){
        var teacher = teacherService.getById(id);
        return ResponseUtil.ok("Teacher retrieved successfully", teacher);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TeacherResponse>> createTeacher(@Valid @RequestBody TeacherRequest request){
        var teacher = teacherService.create(request);
        return ResponseUtil.created("Create Successfully", teacher);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteTeacher(@PathVariable long id){
        teacherService.delete(id);
        return ResponseUtil.deleted("Deleted Successfully");
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<TeacherResponse>> updateTeacher(@PathVariable long id, @Valid @RequestBody TeacherPatchRequest request ){
        var teacher = teacherService.update(id, request);


        return ResponseUtil.ok("Update Successfully", teacher);
    }


}
