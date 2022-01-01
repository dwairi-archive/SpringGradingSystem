package com.mdwairy.system.service.registration;

import com.mdwairy.system.domain.CourseRegistration;
import com.mdwairy.system.dto.CourseSummaryDTO;

import java.util.List;

public interface CourseRegistrationService {

    List<CourseRegistration> findAll(String studentNumber);
    CourseRegistration findByStudentNumber(String studentNumber, String courseNumber);
    CourseSummaryDTO getCourseSummary(String courseNumber);
}
