package com.login360.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentAttendanceInfoDto {

	private long id;

	private String attDate;

	private long topicId;
	
	private String topic;

	private String description;

	private long totalPresent;

	private long totalAbsent;
	
	private long average;

	private long batchId;

	private String batchName;
	
	private String status;
	
	private List<StudentAttendanceDto> studentAttendanceDtos;

}
