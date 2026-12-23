package com.example.student_api.mapper;

import com.example.student_api.dto.course.CourseRequest;
import com.example.student_api.dto.course.CourseResponse;
import com.example.student_api.entity.Course;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {
    public CourseResponse toResponse(Course course) {

        return new CourseResponse(
                course.getId(),
                course.getName(),
                course.getCode(),
                course.getDescription(),
                course.getCredits(),
                course.getPrice(),
                course.getLevel(),
                course.getActive(),
                course.getDepartment() != null
                        ? course.getDepartment().getName() : null,
                course.getTeacher() != null
                        ? course.getTeacher().getFirstName() + " " + course.getTeacher().getLastName()
                        : null

        );
    }

    public Course toEntity(CourseRequest request){
        Course course = new Course();
        course.setName(request.name());
        course.setCode(request.code());
        course.setCredits(request.credits());
        course.setPrice(request.price());
        course.setDescription(request.description());
        course.setLevel(request.level());
        return course;
    }
    public void updateEntity(Course course, CourseRequest request){
        if(request.name() != null){
            course.setName(request.name());
        }
//        course.setCode(request.code());
        if (request.code() != null) {
            course.setCode(request.code());      // keep the old code if none is sent
        }
        if(request.credits() != null ){
            course.setCredits(request.credits());
        }
        if(request.description() != null ){
            course.setDescription(request.description());
        }
        if(request.level() != null){
            course.setLevel(request.level());
        }
    }

}
