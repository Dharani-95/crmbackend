package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BatchesDto {
	
	private long id;
	private String courseCode;
	private String courseName;
	private String title;
	private String scheduleTime;
	private String startDate;
	private long syllabusId;
	private String syllabusName;
	private String endDate;
	private String trainnerId;
	private String trainnerName;
	private String altTrainnerId;
	private String courseProfile;
	private String altTrainnerName;
	private String reportingId;
	private String repotingName;
	private String classType;
	private String description;
	private int progress;
	private String status;
	private String color;
	private String branchCode;
	private String branchName;
	private String hallNo;
	private long studentCount;

}
