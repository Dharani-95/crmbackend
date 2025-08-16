package com.login360.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Batches;
import com.login360.model.StudentAttendanceInfo;

@Repository
public interface StudentAttendanceInfoRepositoryService extends JpaRepository<StudentAttendanceInfo, Long> {

	StudentAttendanceInfo findBybatchAndAttDate(Batches batch, String attDate);

	List<StudentAttendanceInfo> findBybatch(Batches batchId);

	List<StudentAttendanceInfo> findBybatchAndStatus(Batches batches, String completed);

	int countBybatch(Batches batch);

}
