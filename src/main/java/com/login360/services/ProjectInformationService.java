package com.login360.services;

import java.util.List;

import com.login360.dto.ProjectInformatonDto;
import com.login360.model.ProjectInformation;

public interface ProjectInformationService {
	
	ProjectInformation saveProjectInformation(ProjectInformatonDto projectInformationDto);
	
	List<ProjectInformatonDto> getAllProjectInformations();
	
	List<ProjectInformatonDto> getProjectInformationByStudentId(Long studentId);
	
	boolean deleteProjectInformation(Long id);
	
}
