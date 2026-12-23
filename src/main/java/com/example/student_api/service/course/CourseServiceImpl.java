package com.example.student_api.service.course;
import com.example.student_api.dto.course.CourseRequest;
import com.example.student_api.dto.course.CourseResponse;
import com.example.student_api.dto.PageResponse;
import com.example.student_api.exception.UserNotFoundException;
import com.example.student_api.mapper.CourseMapper;
import com.example.student_api.repository.CourseRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public PageResponse<CourseResponse> getAll(Pageable pageable) {
        Page<CourseResponse> coursePage = courseRepository.findAll(pageable)
                .map(courseMapper::toResponse);
        return PageResponse.from(coursePage);
    }

    @Override
    public CourseResponse getById(long id) {
        return courseRepository.findById(id).map(courseMapper::toResponse).orElseThrow(
                ()-> new UserNotFoundException("Course not found with id: " + id)
        );
    }

    @Override
    @Transactional
    public CourseResponse create(CourseRequest request) {
        var course = courseMapper.toEntity(request);
        var savedCourse = courseRepository.save(course);
        return courseMapper.toResponse(savedCourse);
    }

    @Override
    public void delete(long id) {
        courseRepository.deleteById(id);
    }

    @Override
    @Transactional
    public CourseResponse update(long id, CourseRequest request) {
        var course = courseRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException("Course not found with id: " + id)
        );
        if(request.code() != null && !request.code().equals(course.getCode()) && courseRepository.existsByCode(request.code())){
            throw new RuntimeException("Course code already exists");
        }

        courseMapper.updateEntity(course, request);

        if(request.code() != null && !request.code().equals(course.getCode())){
            course.setCode(request.code());
        }
        return courseMapper.toResponse(course);
    }

}
