package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.AppUsers;
import com.login360.model.Batches;
import com.login360.model.Branch;
import com.login360.model.Courses;

@Repository
public interface BatchesRepositoryService extends JpaRepository<Batches, Long> {
	
	List<Batches> findAllByOrderByIdDesc();

	List<Batches> findBystatus(String status);

	List<Batches> findBycourse(Courses course);

	List<Batches> findBystatusAndCourse(String status, Courses course);

	List<Batches> findByTrainnerOrAltTrainnerOrReportingOrderByIdDesc(AppUsers appUsers, AppUsers appUsers2, AppUsers appUsers3);

	List<Batches> findByCourseAndStatusNot(Courses course, String closed);

	List<Batches> findAllByStatusNot(String closed);

	List<Batches> findAllByBranchAndStatusOrderByIdDesc(Branch branch, String status);

	List<Batches> findAllByStartDateContains(String nextMonth);

}
