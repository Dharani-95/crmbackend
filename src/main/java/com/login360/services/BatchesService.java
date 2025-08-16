package com.login360.services;

import java.util.List;

import com.login360.dto.BatchesDto;
import com.login360.dto.SyllabusTopicsDto;
import com.login360.model.Batches;

public interface BatchesService {

	Batches saveOrUpdateBatch(BatchesDto batchesDto);

	List<BatchesDto> getAllBatchDetails();

	List<BatchesDto> getBatchesByStatus(String status);

	List<BatchesDto> getBatchesByCourse(String courseCode);

	List<BatchesDto> getBatchesByStatusAndCourse(String status, String courseCode);
	
	Batches getBatch(Long id);

	List<BatchesDto> getBatchesByUid(String uid, String branchCode, String status);

	List<SyllabusTopicsDto> getBatchesBySyllabusTopic(long batchId);

	BatchesDto frameBatchResponse(Batches batch);

	boolean deleteBatch(long id);

	List<BatchesDto> getNextUpcoming();

	List<BatchesDto> getCurrentMonth();

	List<BatchesDto> getAllBatchDetails(String branchCode, String status);

}
