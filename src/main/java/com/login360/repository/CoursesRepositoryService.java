package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Courses;

@Repository
public interface CoursesRepositoryService extends JpaRepository<Courses, Long> {

	List<Courses> findAllByOrderByIdDesc();

	List<Courses> findAllByActive(boolean b);

	Courses findByCode(String courseCode);

}
