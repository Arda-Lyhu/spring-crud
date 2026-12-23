package com.example.student_api.mapper;

import com.example.student_api.dto.user.AuthRequest;
import com.example.student_api.dto.user.AuthResponse;
import com.example.student_api.entity.User;
import org.springframework.stereotype.Component;

@Component
public class AuthMapper {
    public User toEntity(AuthRequest request){
        var auth = new User();
        auth.setUsername(request.username());
        auth.setPassword(request.password());
        return auth;
    }

    public AuthResponse toResponse(User request){
        return new AuthResponse(
                request.getId(),
                request.getUsername(),
                request.getUsername()
        );
    }

    public void updateAuth(User auth, AuthRequest request){
        auth.setUsername(request.username());
        auth.setPassword(request.password());
    }
}
