package com.example.student_api.service.teacher;

import com.example.student_api.dto.PageResponse;
import com.example.student_api.dto.Teacher.TeacherPatchRequest;
import com.example.student_api.dto.Teacher.TeacherRequest;
import com.example.student_api.dto.Teacher.TeacherResponse;
import com.example.student_api.exception.UserNotFoundException;
import com.example.student_api.mapper.TeacherMapper;
import com.example.student_api.repository.TeacherRepository;
import com.sun.jdi.request.DuplicateRequestException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class TeacherServiceImpl implements TeacherService{
    private final TeacherRepository repository;
    private final TeacherMapper mapper;

    @Override
    public PageResponse<TeacherResponse> getAll(Pageable pageable) {
        Page<TeacherResponse> teacherPage = repository.findAll(pageable)
                .map(mapper::toResponse);
        return PageResponse.from(teacherPage);
    }

    @Override
    public TeacherResponse getById(long id) {
       return repository.findById(id).map(mapper::toResponse).orElseThrow(
               ()-> new UserNotFoundException("Teacher not found with id: " + id)
       );
    }

    @Override
    public TeacherResponse create(TeacherRequest request) {
        var teacher = mapper.toEntity(request);
        var savedTeacher = repository.save(teacher);
        return mapper.toResponse(savedTeacher);
    }

    @Override
    @Transactional
    public TeacherResponse update(long id, TeacherPatchRequest request) {
        var teacher = repository.findById(id).orElseThrow(
                ()-> new UserNotFoundException("Teacher not found with id: " + id)
        );
        if (request.email() != null
                && !request.email().equalsIgnoreCase(teacher.getEmail())
                && repository.existsByEmail(request.email())) {
            throw new DuplicateRequestException("Email already exists: " + request.email());
        }
        mapper.updateEntity(teacher, request);
        return mapper.toResponse(teacher);
    }

    @Override
    public void delete(long id) {
         repository.deleteById(id);
    }
}
