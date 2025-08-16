package com.login360.dto;

import java.util.Map;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OverallReportDto {
	
	private long studentOnboardId;
	private String studentName;
	private String courseName;
	private Map<String, Boolean> attRepost;
	private long totalPresent; 
    private long totalAbsent; 
    private double attendancePercentage;
}
