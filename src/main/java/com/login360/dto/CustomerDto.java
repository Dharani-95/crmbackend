package com.login360.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDto {

	private long id;

	private String name;

	private String cid;

	private String mobileNumber;

	private String qualification;

	private String department;

	private int passedOutYear;

	private String priority;

	private String fresherOrExprienceCode;

	private String fresherOrExprienceName;

	private String leadsCode;

	private String leadsName;

	private String gender;

	private String classType;

	private String courseCode;

	private String courseName;

	private String statusCode;

	private String statusName;

	private String assigneeId;

	private String assigneeName;

	private String reportingId;

	private String reportingName;

	private String enquiryDate;

	private String location;

	private double amount;

	private String paymentStatus;

	private String joinDate;

	private String completeDate;

	private String profile;

	private String emailId;

	private String lastFollowup;

	private String createdBy;

	private String createdDate;

	private String updatedDate;

	private String upadatedBy;

	private String assigneeColor;

	private String reportingColor;

	private String branchCode;

	private String branchName;
	
	private double totalFees;
	
	private double pendingFees;

	public CustomerDto(long id, String cid, String name, String mobileNumber, String enquiryDate, String priority,
			String qualification, String department, String gender, String classType, String location, String joinDate,
			String completeDate, String emailId, String statusCode, String statusName, String courseCode,
			String courseName, String fresherOrExprienceCode, String fresherOrExprienceName, String leadsCode,
			String leadsName, String branchCode, String branchName, String assigneeId, String assigneeName,
			String assigneeColor, String reportingId, String reportingName, String reportingColor, String createdDate,
			String updatedDate, String createdBy, String upadatedBy, String profile,int passedOutYear) {
		this.id = id;
		this.cid = cid;
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.enquiryDate = enquiryDate;
		this.priority = priority;
		this.qualification = qualification;
		this.department = department;
		this.gender = gender;
		this.classType = classType;
		this.location = location;
		this.joinDate = joinDate;
		this.completeDate = completeDate;
		this.emailId = emailId;
		this.statusCode = statusCode;
		this.statusName = statusName;
		this.courseCode = courseCode;
		this.courseName = courseName;
		this.fresherOrExprienceCode = fresherOrExprienceCode;
		this.fresherOrExprienceName = fresherOrExprienceName;
		this.leadsCode = leadsCode;
		this.leadsName = leadsName;
		this.branchCode = branchCode;
		this.branchName = branchName;
		this.assigneeId = assigneeId;
		this.assigneeName = assigneeName;
		this.assigneeColor = assigneeColor;
		this.reportingId = reportingId;
		this.reportingName = reportingName;
		this.reportingColor = reportingColor;
		this.createdDate = createdDate;
		this.updatedDate = updatedDate;
		this.createdBy = createdBy;
		this.upadatedBy = upadatedBy;
		this.profile = profile;
		this.passedOutYear = passedOutYear;
		
	}

}
