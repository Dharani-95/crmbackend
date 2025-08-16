package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatusDto {
	

	public long id;

	private String code;

	private String name;
	
	private String description;
	
	private boolean active;
	
	private int series;

}
