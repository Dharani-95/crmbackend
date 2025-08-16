package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.login360.model.Syllabus;
import com.login360.model.SyllabusTopics;

import jakarta.transaction.Transactional;

@Repository
public interface SyllabusTopicsRepositoryService extends JpaRepository<SyllabusTopics, Long> {

	List<SyllabusTopics> findBysyllabus(Syllabus syllabus);
	
	@Transactional
	@Modifying
	void deleteByid(long id);

	@Transactional
	@Modifying
	void deleteBysyllabus(Syllabus syllabus);

}
