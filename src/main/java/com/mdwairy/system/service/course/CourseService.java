package com.mdwairy.system.service.course;

import com.mdwairy.system.domain.Course;

public interface CourseService {
    Course findByNumber(String number);
}
