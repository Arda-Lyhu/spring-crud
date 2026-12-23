package com.example.student_api.service.user;

import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.user.AuthRequest;
import com.example.student_api.dto.user.AuthResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AuthService {
    AuthResponse createAuth(AuthRequest request);
    PageResponse<AuthResponse> getAuth(Pageable pageable);
    AuthResponse getAuthById(long id);
    AuthResponse updateAuth(long id, AuthRequest request);
    void deleteAuth(long id);
}
