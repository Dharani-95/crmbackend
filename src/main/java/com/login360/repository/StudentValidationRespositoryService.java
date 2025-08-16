package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.login360.model.StudentValidation;
import com.login360.model.ValidationInfo;

import jakarta.transaction.Transactional;

@Repository
public interface StudentValidationRespositoryService extends JpaRepository<StudentValidation, Long> {

	List<StudentValidation> findByvalidationInfo(ValidationInfo validationInfo);

	@Transactional
	@Modifying
	void deleteByvalidationInfo(ValidationInfo savedInfo);

}
