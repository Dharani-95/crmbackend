package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseDto {
	
	public long id;

	private String code;

	private String name;

	private String description;

	private boolean active;
	
	private String profile;
	
	private double fees;
	
	private String duration;
	
	private String coursesTypeCode;
	
	private String coursesTypeName;

}
