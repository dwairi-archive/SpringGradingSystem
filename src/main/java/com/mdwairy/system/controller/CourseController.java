package com.mdwairy.system.controller;

import com.mdwairy.system.dto.CourseDTO;
import com.mdwairy.system.dto.CourseSummaryDTO;
import com.mdwairy.system.mapper.CourseMapper;
import com.mdwairy.system.service.course.CourseService;
import com.mdwairy.system.service.registration.CourseRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/courses", produces = "application/json")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;
    private final CourseRegistrationService courseRegistrationService;

    @GetMapping("/{courseNumber}")
    public CourseDTO findByNumber(@PathVariable String courseNumber) {
        return CourseMapper.INSTANCE.toCourseDTO(courseService.findByNumber(courseNumber));
    }

    @GetMapping("/{courseNumber}/summary")
    public CourseSummaryDTO findCourseSummary(@PathVariable String courseNumber) {
        return courseRegistrationService.getCourseSummary(courseNumber);
    }
}
