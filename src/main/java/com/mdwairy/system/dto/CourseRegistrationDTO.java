package com.mdwairy.system.dto;

import lombok.Data;

@Data
public class CourseRegistrationDTO {
    private String studentFirstname;
    private String studentLastname;
    private String studentNumber;
    private String courseNumber;
    private String courseName;
    private double grade;
}
