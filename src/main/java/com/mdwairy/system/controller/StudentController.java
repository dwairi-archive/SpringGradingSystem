package com.mdwairy.system.controller;

import com.mdwairy.system.domain.Student;
import com.mdwairy.system.dto.StudentDTO;
import com.mdwairy.system.mapper.StudentMapper;
import com.mdwairy.system.service.student.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/students", produces = "application/json")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/{studentNumber}")
    public StudentDTO findStudent(@PathVariable String studentNumber) {
        return StudentMapper.INSTANCE.toStudentDTO(studentService.findByNumber(studentNumber));
    }
}
