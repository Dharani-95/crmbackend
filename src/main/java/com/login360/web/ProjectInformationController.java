package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.ProjectInformatonDto;
import com.login360.model.ProjectInformation;
import com.login360.services.ProjectInformationService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/projectInformation")
public class ProjectInformationController {

	private final ProjectInformationService projectInformationService;

	public ProjectInformationController(ProjectInformationService projectInformationService) {
		this.projectInformationService = projectInformationService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveProjectInformation(
			@RequestBody ProjectInformatonDto projectInformatonDto, HttpServletRequest request) {
		log.debug("saveProjectInformation {}", projectInformatonDto);
		try {
			final ProjectInformation projectInformation = projectInformationService
					.saveProjectInformation(projectInformatonDto);
			if (projectInformation != null) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving project information: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<ProjectInformatonDto>> getAllProjectInfo() {
		log.info("getAllProjectInfo");
		try {
			final List<ProjectInformatonDto> projectInfos = projectInformationService.getAllProjectInformations();
			return new ResponseEntity<>(projectInfos, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all project information: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/projects/{studentId}")
	public ResponseEntity<List<ProjectInformatonDto>> getProjectInformation(@PathVariable Long studentId) {
		log.debug("getProjectInformation for studentId {}", studentId);
		try {
			final List<ProjectInformatonDto> projectInfos = projectInformationService
					.getProjectInformationByStudentId(studentId);
			if (projectInfos.isEmpty()) {
				return new ResponseEntity<>(HttpStatus.NO_CONTENT);
			}
			return new ResponseEntity<>(projectInfos, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching project information for student {}: {}", studentId, e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteProject(@PathVariable Long id, HttpServletRequest request) {
		log.debug("deleteProject {}", id);
		try {
			final boolean isDeleted = projectInformationService.deleteProjectInformation(id);
			if (isDeleted) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error deleting project with ID {}: {}", id, e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
