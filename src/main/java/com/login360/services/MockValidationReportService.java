package com.login360.services;

import java.util.List;

import com.login360.dto.MockValidationReportDto;

public interface MockValidationReportService {

	boolean saveValidationReport(MockValidationReportDto validationReportDto);

	List<MockValidationReportDto> getValidationReport(long batchId);

}
