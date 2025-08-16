package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.StudentAttendanceRepositoryImpl;
import com.login360.dto.StudentAttendanceDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.StudentAttendance;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.StudentOnboard;
import com.login360.services.StudentAttendanceService;
import com.login360.services.StudentOnboardService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class StudentAttendanceServiceImp implements StudentAttendanceService {

	private final StudentOnboardService studentOnboardService;
	private final StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl;

	public StudentAttendanceServiceImp(StudentOnboardService studentOnboardService,
			StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl) {
		this.studentOnboardService = studentOnboardService;
		this.studentAttendanceRepositoryImpl = studentAttendanceRepositoryImpl;
	}

	@Override
	public StudentAttendance saveStudentAttendance(StudentAttendanceDto studentAttendanceDto,
			StudentAttendanceInfo studentAttendanceInfo) {
		log.info("Saving student attendance for student on board ID: {}", studentAttendanceDto.getStudentOnboardId());
		try {
			final StudentAttendance suAttendance = new StudentAttendance();
			suAttendance.setId(studentAttendanceDto.getId());
			suAttendance.setStudentAttendanceInfo(studentAttendanceInfo);
			suAttendance.setStudentOnboard(
					studentOnboardService.getStudentOnboard(studentAttendanceDto.getStudentOnboardId()));
			suAttendance.setAttendance(studentAttendanceDto.isAttendance());
			final StudentAttendance savedAttendance = studentAttendanceRepositoryImpl.save(suAttendance);
			log.info("Successfully saved attendance for student: {}", studentAttendanceDto.getStudentOnboardId());
			return savedAttendance;
		} catch (Exception e) {
			log.error("Error saving student attendance for student on board ID: {}",
					studentAttendanceDto.getStudentOnboardId(), e);
			throw new CustomRuntimeException(ExceptionMessageUtil.STUDENT_ATTENDANCE_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentAttendanceDto> getAttendance(StudentAttendanceInfo studentAttendanceInfo) {
		log.info("Fetching attendance for student attendance info ID: {}", studentAttendanceInfo.getId());
		try {
			return studentAttendanceRepositoryImpl.findBystudentAttendanceInfo(studentAttendanceInfo).stream()
					.map(this::frameResponse).toList();
		} catch (Exception e) {
			log.error("Error fetching attendance for student attendance info ID: {}", studentAttendanceInfo.getId(), e);
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentAttendance> getAttendanceInfoByStudent(StudentOnboard studentOnboard) {
		log.info("Fetching attendance information for student onboard ID: {}", studentOnboard.getId());
		try {
			return studentAttendanceRepositoryImpl.findBystudentOnboard(studentOnboard);
		} catch (Exception e) {
			log.error("Error fetching attendance info for student onboard ID: {}", studentOnboard.getId(), e);
			return Collections.emptyList();
		}
	}

	private StudentAttendanceDto frameResponse(StudentAttendance att) {
		StudentAttendanceDto studentAttendanceDto = new StudentAttendanceDto();
		studentAttendanceDto.setId(att.getId());
		studentAttendanceDto.setAttendance(att.isAttendance());
		studentAttendanceDto.setBillNo(att.getStudentOnboard().getBillNumber());
		studentAttendanceDto.setMobileNumber(att.getStudentOnboard().getCustomer().getMobileNumber());
		studentAttendanceDto.setStudentAttendanceInfoId(att.getStudentAttendanceInfo().getId());
		studentAttendanceDto.setStudentName(att.getStudentOnboard().getCustomer().getName());
		studentAttendanceDto.setStudentOnboardId(att.getStudentOnboard().getId());
		return studentAttendanceDto;
	}

	@Override
	public long countPresentAndAbsent(StudentAttendanceInfo studentAttendanceInfo, boolean attendance) {
		log.info(
				"Counting attendance status (Present/Absent) for student attendance info ID: {} and attendance status: {}",
				studentAttendanceInfo.getId(), attendance);
		try {
			return studentAttendanceRepositoryImpl.countBystudentAttendanceInfoAndAttendance(studentAttendanceInfo,
					attendance);
		} catch (Exception e) {
			log.error("Error counting attendance status for student attendance info ID: {} and attendance status: {}",
					studentAttendanceInfo.getId(), attendance, e);
			return 0;
		}
	}
}
