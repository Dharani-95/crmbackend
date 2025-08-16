package com.login360.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class CrmSearchDto {
	
	private String searchType;
	private String fromDate;
	private String toDate;
	private List<String> statusCode;
	private String assigneeId;
	private String location;
	private List<String> leadCode;
	private String courseCode;
	private String priority;
	private String classType;
	private String branchCode;
	
	
}
