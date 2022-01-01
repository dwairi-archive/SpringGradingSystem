package com.mdwairy.system.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CourseSummaryDTO {
    private String courseNumber;
    private String courseName;
    private double average;
    private double median;
    private double highestMark;
    private double lowestMark;
}
