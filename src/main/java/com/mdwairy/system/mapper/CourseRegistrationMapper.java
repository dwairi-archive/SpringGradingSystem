package com.mdwairy.system.mapper;

import com.mdwairy.system.domain.CourseRegistration;
import com.mdwairy.system.dto.CourseRegistrationDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CourseRegistrationMapper {
    CourseRegistrationMapper INSTANCE = Mappers.getMapper(CourseRegistrationMapper.class);

    @Mapping(source = "student.firstname", target = "studentFirstname")
    @Mapping(source = "student.lastname", target = "studentLastname")
    @Mapping(source = "student.number", target = "studentNumber")
    @Mapping(source = "course.number", target = "courseNumber")
    @Mapping(source = "course.name", target = "courseName")
    CourseRegistrationDTO toCourseRegistrationDTO(CourseRegistration courseRegistration);
}
