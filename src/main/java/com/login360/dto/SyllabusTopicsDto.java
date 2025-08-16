package com.login360.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SyllabusTopicsDto {

	private long id;

	private String title;

	private double estimation;

	private String description;

	private String status;
	
	private long syllabusId;

	private String topicNumber;

}
