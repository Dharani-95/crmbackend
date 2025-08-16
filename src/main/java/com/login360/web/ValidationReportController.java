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

import com.login360.dto.ValidationReportDto;
import com.login360.services.ValidationReportService;
import com.login360.util.FrameResponseUtil;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/validation/report")
public class ValidationReportController {

	private final ValidationReportService validationReportService;

	public ValidationReportController(ValidationReportService validationReportService) {
		this.validationReportService = validationReportService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveValidationReport(
			@RequestBody @Valid ValidationReportDto validationReportDto) {
		log.info("saveValidationReport with report: {}", validationReportDto);
		try {
			final boolean isSaved = validationReportService.saveValidationReport(validationReportDto);
			if (isSaved) {
				log.info("Validation report saved successfully");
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
	public ResponseEntity<List<ValidationReportDto>> getAllValidationByBatch(@PathVariable long batchId){
		log.info("getAllValidationByBatch {}", batchId);
		return new ResponseEntity<>(validationReportService.getValidationReport(batchId),HttpStatus.OK);
	}

}
