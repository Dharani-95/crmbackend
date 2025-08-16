package com.login360.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ValidationReportDto {
	private long id;
	private long batchId;
	private String batchName;
	private String validationDate;
	private Integer totalMarks;
	private long totalAttend;
	private long totalAbsent;
	private List<ValidationsDto> validationMarks;
}
