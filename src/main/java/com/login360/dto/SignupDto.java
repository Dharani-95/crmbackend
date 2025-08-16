package com.login360.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class SignupDto {

	public long id;

	private String userName;

	private String email;
	
	private String mobileNumber;
	
	private String gender;

	private String password;

	private String deptCode;

	private String designCode;

	private String roleCode;
	
	private boolean active;
	
	private String profile;
	
	private String reportingId;
	
	private String reportingName;
	
	private String joiningDate;
	
	private String color;

}
