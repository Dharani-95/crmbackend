package com.login360.services;

import java.util.List;

import com.login360.dto.ValidationReportDto;

public interface ValidationReportService {

	boolean saveValidationReport(ValidationReportDto validationReportDto);

	List<ValidationReportDto> getValidationReport(long batchId);

}
