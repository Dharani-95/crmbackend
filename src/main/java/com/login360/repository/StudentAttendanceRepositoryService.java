package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.login360.model.StudentAttendance;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.StudentOnboard;

import jakarta.transaction.Transactional;

@Repository
public interface StudentAttendanceRepositoryService
		extends JpaRepository<StudentAttendance, Long>, JpaSpecificationExecutor<StudentAttendance> {

	List<StudentAttendance> findBystudentAttendanceInfo(StudentAttendanceInfo studentAttendanceInfo);

	long countBystudentAttendanceInfoAndAttendance(StudentAttendanceInfo studentAttendanceInfo, boolean attendance);

	List<StudentAttendance> findBystudentOnboard(StudentOnboard studentOnboard);

	@Transactional
	@Modifying
	void deleteBystudentOnboard(StudentOnboard studentOnboard);

}
