package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentOnboardResponseDto {
	
	private long id;
	private String studentName;
	private String mobileNumber;
	private String cid;
	private String courseName;
	private String courseCode;
	private Long batchId;
	private String batchTitle;
	private String scheduleTime;
	private String startDate;
	private String endDate;
	private String trainnerId;
	private String trainnerName;
	private String altTrainnerId;
	private String altTrainnerName;
	private String reportingId;
	private String reportingName;
	private String status;
	private String billNo;
    private String color;
}
