package com.mdwairy.system.service.course;

import com.mdwairy.system.domain.Course;
import com.mdwairy.system.exception.ResourceNotFoundException;
import com.mdwairy.system.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseServiceJPA implements CourseService {

    private final CourseRepository courseRepository;

    @Override
    public Course findByNumber(String number) {
        return courseRepository.findByNumber(number).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }
}
