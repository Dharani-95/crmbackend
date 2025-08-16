package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.CoursesType;

@Repository
public interface CoursesTypeRepositoryService extends JpaRepository<CoursesType, Long> {

	List<CoursesType> findAllByActive(boolean b);

	List<CoursesType> findAllByOrderByIdDesc();
	
	CoursesType findBycode(String typeCode);

}
