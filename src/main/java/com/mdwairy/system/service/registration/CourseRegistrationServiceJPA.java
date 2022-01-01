package com.mdwairy.system.service.registration;

import com.mdwairy.system.domain.Course;
import com.mdwairy.system.domain.CourseRegistration;
import com.mdwairy.system.domain.Student;
import com.mdwairy.system.dto.CourseSummaryDTO;
import com.mdwairy.system.exception.ResourceNotFoundException;
import com.mdwairy.system.repository.CourseRegistrationRepository;
import com.mdwairy.system.service.course.CourseService;
import com.mdwairy.system.service.student.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseRegistrationServiceJPA implements CourseRegistrationService {

    private final CourseRegistrationRepository courseRegistrationRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    @Override
    public List<CourseRegistration> findAll(String studentNumber) {
        Student student = studentService.findByNumber(studentNumber);
        return courseRegistrationRepository.findAllByStudent(student);
    }

    @Override
    public CourseRegistration findByStudentNumber(String studentNumber, String courseNumber) {
        Student student = studentService.findByNumber(studentNumber);
        Course course = courseService.findByNumber(courseNumber);
        return courseRegistrationRepository.findByStudentAndCourse(student, course)
                .orElseThrow(() -> new ResourceNotFoundException("Course Registration not found "));
    }

    @Override
    public CourseSummaryDTO getCourseSummary(String courseNumber) {
        Course course = courseService.findByNumber(courseNumber);
        List<CourseRegistration> registrations = courseRegistrationRepository.findAllByCourse(course);
        List<Double> courseGrades = registrations.stream().map(CourseRegistration::getGrade).collect(Collectors.toList());
        double average = calculateAverage(courseGrades);
        double median = calculateMedian(courseGrades);
        double highestGrade = Collections.max(courseGrades);
        double lowestGrade = Collections.min(courseGrades);
        return CourseSummaryDTO.builder()
                .courseName(course.getName())
                .courseNumber(course.getNumber())
                .average(average)
                .median(median)
                .highestMark(highestGrade)
                .lowestMark(lowestGrade)
                .build();
    }

    private double calculateMedian(List<Double> grades) {
        Collections.sort(grades);
        int size = grades.size();
        if (size % 2 == 0)
            return (grades.get(size / 2) + grades.get(size / 2 - 1)) / 2;
        return grades.get(size / 2);
    }

    private double calculateAverage(List<Double> grades) {
        return grades.stream().mapToDouble(x -> x).average().orElse(Double.NaN);
    }

}
