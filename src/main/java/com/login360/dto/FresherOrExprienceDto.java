package com.login360.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class FresherOrExprienceDto {
	
	public long id;

	private String code;

	private String name;
	
	private String description;

	private boolean active;

}
