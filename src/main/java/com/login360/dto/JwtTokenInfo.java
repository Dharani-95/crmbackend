package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JwtTokenInfo {
	private String email;
	private String uid;
	private String userName;
	private String deptCode;
	private String desigCode;
	private String roleCode;
	private String roleName;
}
