package com.mdwairy.system.service.student;

import com.mdwairy.system.domain.Student;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface StudentService extends UserDetailsService {

    Student findByNumber(String number);
}
