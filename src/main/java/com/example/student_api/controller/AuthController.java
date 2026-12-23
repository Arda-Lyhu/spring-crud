package com.example.student_api.controller;

import com.example.student_api.dto.ApiResponse;
import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.ResponseUtil;
import com.example.student_api.dto.user.AuthRequest;
import com.example.student_api.dto.user.AuthResponse;
import com.example.student_api.service.user.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<AuthResponse>> createAuth(@Valid @RequestBody AuthRequest request){
        var auth = authService.createAuth(request);
        return ResponseUtil.created("Create Auth Successfully", auth);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<AuthResponse>>> getAllAuth(@ParameterObject Pageable pageable) {
        var auth = authService.getAuth(pageable);
        return ResponseUtil.ok("Success", auth);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AuthResponse>> getAuthById(@PathVariable long id){
        var auth = authService.getAuthById(id);
        return ResponseUtil.ok("Auth Successfully", auth);
    }

}
