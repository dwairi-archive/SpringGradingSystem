package com.mdwairy.system.controller;


import com.mdwairy.system.dto.CourseRegistrationDTO;
import com.mdwairy.system.dto.CourseSummaryDTO;
import com.mdwairy.system.mapper.CourseRegistrationMapper;
import com.mdwairy.system.service.registration.CourseRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/students/{studentNumber}/courses")
@RequiredArgsConstructor
public class CourseRegistrationController {

    private final CourseRegistrationService courseRegistrationService;

    @GetMapping
    public List<CourseRegistrationDTO> findAll(@PathVariable String studentNumber) {
        return courseRegistrationService.findAll(studentNumber).stream()
                .map(CourseRegistrationMapper.INSTANCE::toCourseRegistrationDTO).collect(Collectors.toList());
    }

    @GetMapping("/{courseNumber}")
    public CourseRegistrationDTO findByStudentAndCourse(@PathVariable String studentNumber, @PathVariable String courseNumber) {
        return CourseRegistrationMapper.INSTANCE
                .toCourseRegistrationDTO(courseRegistrationService.findByStudentNumber(studentNumber, courseNumber));
    }



}
