package com.mdwairy.system.service.student;

import com.mdwairy.system.domain.Student;
import com.mdwairy.system.dto.StudentDTO;
import com.mdwairy.system.mapper.StudentMapper;
import com.mdwairy.system.repository.StudentRepository;
import com.mdwairy.system.user.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static com.mdwairy.system.constant.UserExceptionMessages.USER_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class StudentServiceJPA implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public UserDetails loadUserByUsername(String number) throws UsernameNotFoundException {
        Optional<Student> studentOptional = studentRepository.findByNumber(number);
        if (studentOptional.isPresent()) {
            Student student = studentOptional.get();
            return new UserPrincipal(student);
        }
        throw new UsernameNotFoundException(USER_NOT_FOUND);
    }

    @Override
    public Student findByNumber(String number) {
        return studentRepository.findByNumber(number).orElseThrow(() -> new UsernameNotFoundException(USER_NOT_FOUND));
    }
}
