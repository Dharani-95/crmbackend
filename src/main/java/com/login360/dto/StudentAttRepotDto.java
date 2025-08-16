package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentAttRepotDto {
	private long id;
	private String studentName;
	private String cid;
	private String mobileNumber;
	private double amount;
	private String paymentStatus;
	private long totalPresent;
	private long totalAbsent;
	private long average;
	private String location;
	private String billNumber;

}
