package com.mdwairy.system.service.course;

import com.mdwairy.system.domain.Course;

import java.util.Optional;

public interface CourseService {
    Course findByNumber(String number);
}
