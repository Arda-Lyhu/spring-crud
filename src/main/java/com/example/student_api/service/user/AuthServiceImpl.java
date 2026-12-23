package com.example.student_api.service.user;

import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.user.AuthRequest;
import com.example.student_api.dto.user.AuthResponse;
import com.example.student_api.exception.UserNotFoundException;
import com.example.student_api.mapper.AuthMapper;
import com.example.student_api.repository.AuthRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor

public class AuthServiceImpl implements AuthService{
    private final AuthMapper authMapper;
    private final AuthRepository authRepository;
    private final PasswordEncoder passwordEncoder; // inject it

    @Override
    public AuthResponse createAuth(AuthRequest request) {
        var auth = authMapper.toEntity(request);
        auth.setPassword(passwordEncoder.encode(request.password())); // request.password() if it's a record
        auth.setRole("STUDENT");   // don't let the caller choose
        auth.setEnabled(true);     // a boolean is false unless set
        var savedAuth = authRepository.save(auth);
        return authMapper.toResponse(savedAuth);
    }

    @Override
    public PageResponse<AuthResponse> getAuth(Pageable pageable) {
        Page<AuthResponse> pageAuth = authRepository.findAll(pageable).map(authMapper::toResponse);

        return PageResponse.from(pageAuth);
    }

    @Override
    public AuthResponse getAuthById(long id) {
        return authRepository.findById(id).map(authMapper::toResponse).orElseThrow(
                ()-> new UserNotFoundException("Auth Not Found")
        );
    }

    @Override
    public AuthResponse updateAuth(long id, AuthRequest request) {
        return null;
    }

    @Override
    public void deleteAuth(long id) {

    }
}
