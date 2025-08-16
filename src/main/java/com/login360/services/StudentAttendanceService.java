package com.login360.services;

import java.util.List;

import com.login360.dto.StudentAttendanceDto;
import com.login360.model.StudentAttendance;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.StudentOnboard;

public interface StudentAttendanceService {

	StudentAttendance saveStudentAttendance(StudentAttendanceDto studentAttendanceDto,
			StudentAttendanceInfo studentAttendanceInfo);

	List<StudentAttendanceDto> getAttendance(StudentAttendanceInfo studentAttendanceInfo);

	long countPresentAndAbsent(StudentAttendanceInfo studentAttendanceInfo, boolean attendance);

	List<StudentAttendance> getAttendanceInfoByStudent(StudentOnboard studentOnboard);

}
