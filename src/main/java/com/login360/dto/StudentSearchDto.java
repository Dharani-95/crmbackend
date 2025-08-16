package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentSearchDto {

	private String fromDate;
	private String toDate;
	private long batch;
	private String attendanceType;

}
