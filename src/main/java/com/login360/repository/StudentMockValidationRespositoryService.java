package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.login360.model.MockValidationInfo;
import com.login360.model.StudentMockValidation;

import jakarta.transaction.Transactional;

@Repository
public interface StudentMockValidationRespositoryService extends JpaRepository<StudentMockValidation, Long> {
	
	List<StudentMockValidation> findByvalidationInfo(MockValidationInfo validationInfo);

	@Transactional
	@Modifying
	void deleteByvalidationInfo(MockValidationInfo savedInfo);
}
