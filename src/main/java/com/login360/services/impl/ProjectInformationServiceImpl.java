package com.login360.services.impl;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.ProjectInformationRepositoryImpl;
import com.login360.dto.ProjectInformatonDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.ProjectInformation;
import com.login360.services.ProjectInformationService;
import com.login360.services.StudentOnboardService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ProjectInformationServiceImpl implements ProjectInformationService {

	private final ProjectInformationRepositoryImpl projectInformationRepositoryImpl;
	private final StudentOnboardService studentOnboardService;

	public ProjectInformationServiceImpl(ProjectInformationRepositoryImpl projectInformationRepositoryImpl,
			StudentOnboardService studentOnboardService) {
		this.projectInformationRepositoryImpl = projectInformationRepositoryImpl;
		this.studentOnboardService = studentOnboardService;
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProjectInformatonDto> getAllProjectInformations() {
		log.info("Fetching all project information");
		try {
			return projectInformationRepositoryImpl.findAll().stream().map(this::generateProjectInformation).toList();
		} catch (Exception e) {
			log.error("Error fetching all project information: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private ProjectInformatonDto generateProjectInformation(ProjectInformation projectInformation) {
		final ProjectInformatonDto projectInformatonDto = new ProjectInformatonDto();
		projectInformatonDto.setId(projectInformation.getId());
		projectInformatonDto.setProjectName(projectInformation.getProjectName());
		projectInformatonDto.setProjectTitle(projectInformation.getProjectTitle());
		projectInformatonDto.setStartDate(projectInformation.getStartDate());
		projectInformatonDto.setEndDate(projectInformation.getEndDate());
		projectInformatonDto.setDomain(projectInformation.getDomain());
		projectInformatonDto.setStatus(projectInformation.getStatus());
		projectInformatonDto.setProjectDescription(projectInformation.getProjectDescription());
		projectInformatonDto.setRoleAndResponsibility(projectInformation.getRoleAndResponsibility());
		projectInformatonDto.setUrl(projectInformation.getUrl());
		if (projectInformation.getStudentOnboard() != null) {
			projectInformatonDto.setStudentId(projectInformation.getStudentOnboard().getId());
		}
		return projectInformatonDto;
	}

	@Override
	public boolean deleteProjectInformation(Long id) {
		log.info("Deleting project information with ID: {}", id);
		try {
			projectInformationRepositoryImpl.deleteById(id);
			return true;
		} catch (Exception e) {
			log.error("Error deleting project information with ID {}: {}", id, e.getMessage());
			return false;
		}
	}

	@Override
	public ProjectInformation saveProjectInformation(ProjectInformatonDto projectInformationDto) {
		log.info("Saving project information");
		try {
			final ProjectInformation projectInformation = new ProjectInformation();
			projectInformation.setId(projectInformationDto.getId());
			projectInformation.setDomain(projectInformationDto.getDomain());
			projectInformation.setProjectName(projectInformationDto.getProjectName());
			projectInformation.setStartDate(projectInformationDto.getStartDate());
			projectInformation.setEndDate(projectInformationDto.getEndDate());
			projectInformation.setProjectDescription(projectInformationDto.getProjectDescription());
			projectInformation.setProjectTitle(projectInformationDto.getProjectName());
			projectInformation.setStatus(projectInformationDto.getStatus());
			projectInformation.setUrl(projectInformationDto.getUrl());
			projectInformation.setRoleAndResponsibility(projectInformationDto.getRoleAndResponsibility());
			if (projectInformationDto.getStudentId() != null) {
				projectInformation.setStudentOnboard(
						studentOnboardService.getStudentOnboard(projectInformationDto.getStudentId()));
			}

			return projectInformationRepositoryImpl.save(projectInformation);
		} catch (Exception e) {
			log.error("Error saving project information: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.PROJECT_NOT_FOUND);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<ProjectInformatonDto> getProjectInformationByStudentId(Long studentId) {
		log.info("Fetching project information for student ID: {}", studentId);
		try {
			final List<ProjectInformation> projectInformationList = projectInformationRepositoryImpl
					.findByStudentOnboardId(studentId);
			if (projectInformationList == null || projectInformationList.isEmpty()) {
				throw new RecordNotFoundException(ExceptionMessageUtil.PROJECT_NOT_FOUND);
			}
			return projectInformationList.stream().map(this::generateProjectInformation).collect(Collectors.toList());
		} catch (RecordNotFoundException e) {
			log.error("No projects found for student ID {}: {}", studentId, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error fetching project information for student ID {}: {}", studentId, e.getMessage());
			return Collections.emptyList();
		}
	}
}
