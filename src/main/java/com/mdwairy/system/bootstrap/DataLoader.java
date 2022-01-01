package com.mdwairy.system.bootstrap;

import com.mdwairy.system.domain.Course;
import com.mdwairy.system.domain.CourseRegistration;
import com.mdwairy.system.domain.Student;
import com.mdwairy.system.repository.CourseRegistrationRepository;
import com.mdwairy.system.repository.CourseRepository;
import com.mdwairy.system.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import static com.mdwairy.system.user.UserRole.ROLE_STUDENT;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final CourseRegistrationRepository courseRegistrationRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Student student1 = Student.builder().number("132714")
                .firstname("Mohammad").lastname("Dwairi")
                .email("mdwairy@gmail.com").password(passwordEncoder.encode("12345")).level(4)
                .major("Computer Science").role(ROLE_STUDENT).build();

        Student student2 = Student.builder().number("133524")
                .firstname("Ahmad").lastname("Yousef")
                .email("ahmad@gmail.com").password(passwordEncoder.encode("123344")).level(3)
                .major("Software Engineering").role(ROLE_STUDENT).build();

        Student student3 = Student.builder().number("134552")
                .firstname("Samer").lastname("Abdallah")
                .email("samer@gmail.com").password(passwordEncoder.encode("144555")).level(3)
                .major("Computer Engineering").role(ROLE_STUDENT).build();

        Course course1 = Course.builder().number("CS475").name("Distributed Systems").creditHours(3).build();
        Course course2 = Course.builder().number("CS385").name("Fundamentals of Multimedia").creditHours(3).build();
        Course course3 = Course.builder().number("CS477").name("Web Technologies").creditHours(2).build();

        CourseRegistration courseRegistration1 = CourseRegistration.builder()
                .student(student1).course(course1)
                .grade(99.3).registeredAt(LocalDateTime.now())
                .build();

        CourseRegistration courseRegistration2 = CourseRegistration.builder()
                .student(student1).course(course2)
                .grade(89.2).registeredAt(LocalDateTime.now())
                .build();

        CourseRegistration courseRegistration3 = CourseRegistration.builder()
                .student(student1).course(course3)
                .grade(93.1).registeredAt(LocalDateTime.now())
                .build();

        CourseRegistration courseRegistration4 = CourseRegistration.builder()
                .student(student2).course(course1)
                .grade(70.3).registeredAt(LocalDateTime.now())
                .build();

        CourseRegistration courseRegistration5 = CourseRegistration.builder()
                .student(student2).course(course3)
                .grade(80.7).registeredAt(LocalDateTime.now())
                .build();

        CourseRegistration courseRegistration6 = CourseRegistration.builder()
                .student(student3).course(course2)
                .grade(95.4).registeredAt(LocalDateTime.now())
                .build();

        studentRepository.save(student1);
        studentRepository.save(student2);
        studentRepository.save(student3);

        courseRepository.save(course1);
        courseRepository.save(course2);
        courseRepository.save(course3);

        courseRegistrationRepository.save(courseRegistration1);
        courseRegistrationRepository.save(courseRegistration2);
        courseRegistrationRepository.save(courseRegistration3);
        courseRegistrationRepository.save(courseRegistration4);
        courseRegistrationRepository.save(courseRegistration5);
        courseRegistrationRepository.save(courseRegistration6);


    }
}
