package com.login360.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TransactionsDto {
	
	private long id;
	private String cid;
	private String uid;
	private String customerName;
	private String mobileNumber;
	private String refId;
	private String paymentStatus;
	private String paymentType;
	private String assigneeName;
	private String tDate;
	private double amount;
	private String description;
	private String course;
	private String billNo;
	private String color;
	private String updatedDate;
	private String updatedBy;
	private String emailId;
	private String branchCode;
	private String branchName;
	
}
