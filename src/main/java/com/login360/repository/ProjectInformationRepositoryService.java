package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.ProjectInformation;

@Repository
public interface ProjectInformationRepositoryService extends JpaRepository<ProjectInformation, Long>{
	
	 List<ProjectInformation> findByStudentOnboardId(Long studentId);

}
