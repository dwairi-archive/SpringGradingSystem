package com.mdwairy.system.mapper;

import com.mdwairy.system.domain.Course;
import com.mdwairy.system.dto.CourseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CourseMapper {

    CourseMapper INSTANCE = Mappers.getMapper(CourseMapper.class);

    CourseDTO toCourseDTO(Course course);

}
