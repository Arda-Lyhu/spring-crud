package com.example.student_api.repository;

import com.example.student_api.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
    // Optional: Add custom query methods if needed
    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);
    boolean existsByCode(String code);

}
