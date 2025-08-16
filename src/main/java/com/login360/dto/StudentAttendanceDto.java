package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentAttendanceDto {

	private long id;
	private long studentAttendanceInfoId;
	private long studentOnboardId;
	private String studentName;
	private String mobileNumber;
	private String billNo;
	private boolean attendance;
	private String location;
	private String batch;

}
