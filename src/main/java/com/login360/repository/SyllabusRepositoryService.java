package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Courses;
import com.login360.model.Syllabus;

@Repository
public interface SyllabusRepositoryService extends JpaRepository<Syllabus, Long> {

	List<Syllabus> findBycourseAndStatus(Courses cource, String active);

}
