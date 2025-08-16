package com.login360.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssigneeChangeDto {
	
	private  long id; 
	
	private String assigneeFrom;
	
	private String assigneeFromName;
	
	private String assigneeTo;
	
	private String assigneeToName;
	
	private String assignDate;
	
	private List<String> status;
	
	private boolean active;
	
	private String color;

}
