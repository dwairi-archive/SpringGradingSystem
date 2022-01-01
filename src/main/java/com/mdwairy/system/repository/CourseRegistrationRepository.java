package com.mdwairy.system.repository;

import com.mdwairy.system.domain.Course;
import com.mdwairy.system.domain.CourseRegistration;
import com.mdwairy.system.domain.Student;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRegistrationRepository extends CrudRepository<CourseRegistration, Integer> {

    List<CourseRegistration> findAllByCourse(Course course);
    List<CourseRegistration> findAllByStudent(Student student);
    Optional<CourseRegistration> findByStudentAndCourse(Student student, Course course);
}
