package com.login360.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MockValidationDto {
	private long id;
	private String studentName;
	private Integer interviewMark;
	private Integer communicationMark;
}
