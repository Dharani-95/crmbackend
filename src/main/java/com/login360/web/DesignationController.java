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

import com.login360.dto.DesignationDto;
import com.login360.model.Designation;
import com.login360.services.DesignationService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/designation")
public class DesignationController {

	private final DesignationService designationService;

	public DesignationController(DesignationService designationService) {
		this.designationService = designationService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveDesignation(@RequestBody DesignationDto designationDto) {
		log.debug("saveDesignation {}", designationDto);
		try {
			final Designation designation = designationService.saveOrUpdateDesignation(designationDto);
			if (designation != null) {
				log.info("Successfully saved/updated designation: {}", designation);
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				log.warn("Failed to save/update designation: {}", designationDto);
				return FrameResponseUtil.generateResponse("Failed to save/update designation", HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error while saving/updating designation: {}", designationDto, e);
			return FrameResponseUtil.generateResponse("Error while saving/updating designation",
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<DesignationDto>> getAllDesignation() {
		log.info("Fetching all designations");
		try {
			final List<DesignationDto> designations = designationService.getAllDesignation();
			return new ResponseEntity<>(designations, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all designations", e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/{deptCode}")
	public ResponseEntity<List<DesignationDto>> getDesignationByDepartment(@PathVariable String deptCode) {
		log.info("Fetching designations for department: {}", deptCode);
		try {
			final List<DesignationDto> designations = designationService.getDesignationsByDepartment(deptCode);
			if (designations != null && !designations.isEmpty()) {
				log.info("Found designations for department: {}", deptCode);
				return new ResponseEntity<>(designations, HttpStatus.OK);
			} else {
				log.warn("No designations found for department: {}", deptCode);
				return new ResponseEntity<>(HttpStatus.NOT_FOUND); // 404 if no designations found
			}
		} catch (Exception e) {
			log.error("Error fetching designations for department: {}", deptCode, e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR); // 500 on error
		}
	}

}
