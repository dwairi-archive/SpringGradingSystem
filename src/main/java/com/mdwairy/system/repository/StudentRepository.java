package com.mdwairy.system.repository;

import com.mdwairy.system.domain.Student;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface StudentRepository extends CrudRepository<Student, Integer> {
    Optional<Student> findByNumber(String stdNumber);
    boolean existsByNumber(String number);
}
