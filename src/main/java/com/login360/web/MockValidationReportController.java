package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.MockValidationReportDto;
import com.login360.services.MockValidationReportService;
import com.login360.util.FrameResponseUtil;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/mock/validation/report")
public class MockValidationReportController {

	private final MockValidationReportService mockValidationReportService;

	public MockValidationReportController(MockValidationReportService mockValidationReportService) {
		this.mockValidationReportService = mockValidationReportService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveValidationReport(
			@RequestBody @Valid MockValidationReportDto validationReportDto) {
		log.info("saveMockValidationReport with report: {}", validationReportDto);
		try {
			final boolean isSaved = mockValidationReportService.saveValidationReport(validationReportDto);
			if (isSaved) {
				log.info("Mock Validation report saved successfully");
				return FrameResponseUtil.generateResponse("Validation report saved successfully", HttpStatus.OK);
			} else {
				log.info("Error occurred while saving validation report");
				return FrameResponseUtil.generateResponse("Validation report save failed", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.info("Error occurred while saving validation report exception");
			return FrameResponseUtil.generateResponse("Error occurred while saving validation report",
					HttpStatus.BAD_REQUEST);
		}
	}

	@GetMapping("/get/{batchId}")
	public ResponseEntity<List<MockValidationReportDto>> getAllValidationByBatch(@PathVariable long batchId) {
		log.info("getAllMockValidationByBatch {}", batchId);
		return new ResponseEntity<>(mockValidationReportService.getValidationReport(batchId), HttpStatus.OK);
	}

}
