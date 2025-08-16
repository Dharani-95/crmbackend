package com.login360.services;

import java.util.List;

import com.login360.dto.StudentOnboardDto;
import com.login360.dto.StudentOnboardResponseDto;
import com.login360.dto.StudentOnboardUpdateDto;
import com.login360.model.StudentOnboard;

public interface StudentOnboardService {

	boolean onboardStudent(StudentOnboardDto studentOnboardDto);

	List<StudentOnboardResponseDto> getStudentOnboardResponse();

	StudentOnboard updateBatch(StudentOnboardUpdateDto studentOnboardUpdateDto);

	List<StudentOnboardResponseDto> getBatchByStudent(String cid);

	List<StudentOnboardResponseDto> getStudentByBatch(long batchId);

	StudentOnboard getStudentOnboard(long id);

	boolean deleteStudentOnboard(long onboardId);
		
	StudentOnboard getByStudentOnBoardId(Long id);

}
