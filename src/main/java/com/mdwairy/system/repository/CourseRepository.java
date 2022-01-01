package com.mdwairy.system.repository;

import com.mdwairy.system.domain.Course;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CourseRepository extends CrudRepository<Course, Integer> {
    Optional<Course> findByNumber(String number);
}
