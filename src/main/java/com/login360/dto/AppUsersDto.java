package com.login360.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@ToString
@Getter
@Setter
public class AppUsersDto  implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 8578915511953860953L;

	private long id;

	private String userName;

	private String email;

	private String password;

	private String uid;

	private String deptCode;

	private String mobileNumber;

	private String gender;

	private String deptName;

	private String designCode;

	private String designName;

	private String roleCode;

	private String roleName;

	private boolean active;
	
	private String profile;
	
	private String reportingId;
	
	private String reportingName;
	
	private String joiningDate;

	private String color;
}
