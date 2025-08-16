package com.login360.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SyllabusDto {

	private long id;

	private String title;

	private String description;

	private String status;

	private String courseCode;

	private String courseName;

	private List<SyllabusTopicsDto> listSyllabusTopic;

}
