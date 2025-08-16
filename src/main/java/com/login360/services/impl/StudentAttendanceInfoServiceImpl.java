package com.login360.services.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.StudentAttendanceInfoRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dao.TransactionRepositoryImpl;
import com.login360.dto.BatchesDto;
import com.login360.dto.OverallReportDto;
import com.login360.dto.StudentAttRepotDto;
import com.login360.dto.StudentAttendanceDto;
import com.login360.dto.StudentAttendanceInfoDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Batches;
import com.login360.model.StudentAttendance;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.StudentOnboard;
import com.login360.model.Transaction;
import com.login360.services.BatchesService;
import com.login360.services.StudentAttendanceInfoService;
import com.login360.services.StudentAttendanceService;
import com.login360.services.SyllabusService;
import com.login360.util.DateUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class StudentAttendanceInfoServiceImpl implements StudentAttendanceInfoService {

	private final StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl;
	private final StudentAttendanceService studentAttendanceService;
	private final BatchesService batchesService;
	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;
	private final SyllabusService syllabusService;
	private final TransactionRepositoryImpl transactionRepositoryImpl;

	public StudentAttendanceInfoServiceImpl(StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl,
			StudentAttendanceService studentAttendanceService, BatchesService batchesService,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl, SyllabusService syllabusService,
			TransactionRepositoryImpl transactionRepositoryImpl) {
		this.studentAttendanceInfoRepositoryImpl = studentAttendanceInfoRepositoryImpl;
		this.studentAttendanceService = studentAttendanceService;
		this.batchesService = batchesService;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.syllabusService = syllabusService;
		this.transactionRepositoryImpl = transactionRepositoryImpl;
	}

	@Override
	public boolean saveStudentAttendance(StudentAttendanceInfoDto studentAttendanceInfoDto) {
		log.info("Saving student attendance for batch: {} on date: {}", studentAttendanceInfoDto.getBatchId(),
				studentAttendanceInfoDto.getAttDate());
		try {
			final StudentAttendanceInfo suAttendanceInfo = new StudentAttendanceInfo();
			suAttendanceInfo.setId(studentAttendanceInfoDto.getId());
			suAttendanceInfo.setAttDate(studentAttendanceInfoDto.getAttDate());
			suAttendanceInfo.setBatch(batchesService.getBatch(studentAttendanceInfoDto.getBatchId()));
			suAttendanceInfo.setDescription(studentAttendanceInfoDto.getDescription());
			suAttendanceInfo.setSyllabusTopics(syllabusService.getTopic(studentAttendanceInfoDto.getTopicId()));
			suAttendanceInfo.setStatus(studentAttendanceInfoDto.getStatus());
			final StudentAttendanceInfo savedInfo = studentAttendanceInfoRepositoryImpl.save(suAttendanceInfo);
			studentAttendanceInfoDto.getStudentAttendanceDtos()
					.forEach(att -> studentAttendanceService.saveStudentAttendance(att, savedInfo));
			log.info("Student attendance saved successfully for batch: {} on date: {}",
					studentAttendanceInfoDto.getBatchId(), studentAttendanceInfoDto.getAttDate());
			return true;
		} catch (Exception e) {
			log.error("Error saving student attendance for batch: {} on date: {}",
					studentAttendanceInfoDto.getBatchId(), studentAttendanceInfoDto.getAttDate(), e);
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public StudentAttendanceInfoDto getAttendanceInfo(long batchId, String attDate) {
		log.info("Fetching attendance info for batch: {} on date: {}", batchId, attDate);
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final StudentAttendanceInfo studentAttendanceInfo = studentAttendanceInfoRepositoryImpl
					.findBybatchAndAttDate(batch, attDate);
			if (studentAttendanceInfo == null) {
				log.error("Attendance info not found for batch: {} on date: {}", batchId, attDate);
				throw new RecordNotFoundException(ExceptionMessageUtil.INFO_NOT_FOUND);
			}
			final List<StudentAttendanceDto> listAttendance = studentAttendanceService
					.getAttendance(studentAttendanceInfo);
			return frameResponse(studentAttendanceInfo, listAttendance);
		} catch (Exception e) {
			log.error("Error fetching attendance info for batch: {} on date: {}", batchId, attDate, e);
			if (e instanceof RecordNotFoundException) {
				throw new RecordNotFoundException(e.getMessage());
			}
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	private StudentAttendanceInfoDto frameResponse(StudentAttendanceInfo studentAttendanceInfo,
			List<StudentAttendanceDto> attendance) {
		final StudentAttendanceInfoDto dto = new StudentAttendanceInfoDto();
		dto.setId(studentAttendanceInfo.getId());
		dto.setAttDate(studentAttendanceInfo.getAttDate());
		dto.setBatchId(studentAttendanceInfo.getBatch().getId());
		dto.setBatchName(studentAttendanceInfo.getBatch().getTitle());
		dto.setDescription(studentAttendanceInfo.getDescription());
		dto.setStatus(studentAttendanceInfo.getStatus());
		dto.setStudentAttendanceDtos(attendance);
		if (attendance == null || attendance.isEmpty()) {
			dto.setTotalPresent(studentAttendanceService.countPresentAndAbsent(studentAttendanceInfo, true));
			dto.setTotalAbsent(studentAttendanceService.countPresentAndAbsent(studentAttendanceInfo, false));
		}
		if (studentAttendanceInfo.getSyllabusTopics() != null) {
			dto.setTopicId(studentAttendanceInfo.getSyllabusTopics().getId());
			dto.setTopic(studentAttendanceInfo.getSyllabusTopics().getTitle());
		}
		return dto;
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentAttendanceInfoDto> getBatchAttendanceReport(long batchId) {
		log.info("Fetching batch attendance report for batch: {}", batchId);
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final List<StudentAttendanceInfo> attendanceInfoList = studentAttendanceInfoRepositoryImpl
					.findBybatch(batch);
			return attendanceInfoList
					.stream().map(att -> frameResponse(att, null)).sorted(Comparator
							.comparing(s -> DateUtil.converStringToDate(s.getAttDate()), Comparator.reverseOrder()))
					.toList();
		} catch (Exception e) {
			log.error("Error fetching batch attendance report for batch: {}", batchId, e);
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Map<String, Object> getBatchAttendanceOverallReport(long batchId) {
		log.info("Fetching overall attendance report for batch: {}", batchId);
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final List<StudentOnboard> studentList = studentOnboardRepositoryImpl.findBybatch(batch);
			final Map<String, Object> reportMap = new HashMap<>();
			reportMap.put("dateInfo", generateDateInfo(batch));
			reportMap.put("stuAtt", generateAttReportOverAll(studentList));
			reportMap.put("batchName", batch.getTitle());
			reportMap.put("trainnerName", batch.getTrainner().getUsername());

			return reportMap;
		} catch (Exception e) {
			log.error("Error fetching overall attendance report for batch: {}", batchId, e);
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	private List<String> generateDateInfo(Batches batch) {
		return studentAttendanceInfoRepositoryImpl.findBybatch(batch).stream()
				.map(s -> DateUtil.formatStringDate(s.getAttDate()))
				.sorted(Comparator.comparing(DateUtil::converStringToDate)).toList();
	}

	private List<OverallReportDto> generateAttReportOverAll(List<StudentOnboard> students) {
		return students.stream().map(student -> {
			final OverallReportDto reportDto = new OverallReportDto();
			reportDto.setStudentOnboardId(student.getId());
			reportDto.setStudentName(student.getCustomer().getName());
			reportDto.setCourseName(student.getCustomer().getCourse().getName());
			final List<StudentAttendance> attendanceList = studentAttendanceService.getAttendanceInfoByStudent(student);
			final Map<String, Boolean> attendance = new HashMap<>();
			attendanceList.forEach(att -> attendance
					.put(DateUtil.formatStringDate(att.getStudentAttendanceInfo().getAttDate()), att.isAttendance()));
			reportDto.setAttRepost(attendance);
			final long totalPresent = attendanceList.stream().filter(StudentAttendance::isAttendance).count();
			final long totalAbsent = attendanceList.stream().filter(att -> !att.isAttendance()).count();
			reportDto.setTotalPresent(totalPresent);
			reportDto.setTotalAbsent(totalAbsent);
			final long totalDays = attendanceList.size();
			final double attendancePercentage = (totalDays > 0) ? ((double) totalPresent / totalDays) * 100 : 0;
			reportDto.setAttendancePercentage(attendancePercentage);
			return reportDto;
		}).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public Map<String, Object> getStudentAttendanceReport(long batchId) {
		log.info("Fetching student attendance report for batch: {}", batchId);
		final Map<String, Object> reportMap = new HashMap<>();
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final int totalDays = studentAttendanceInfoRepositoryImpl.countBybatch(batch);
			final BatchesDto batchDto = batchesService.frameBatchResponse(batch);
			reportMap.put("batchInfo", batchDto);
			final List<StudentAttRepotDto> studentReports = studentOnboardRepositoryImpl.findBybatch(batch).stream()
					.map(student -> frameAttendanceReport(student, totalDays)).toList();
			reportMap.put("attInfo", studentReports);
			return reportMap;
		} catch (Exception e) {
			log.error("Error fetching student attendance report for batch: {}", batchId, e);
			reportMap.put("batchInfo", null);
			reportMap.put("attInfo", new ArrayList<>());
			return reportMap;
		}
	}

	public StudentAttRepotDto frameAttendanceReport(StudentOnboard student, int totalDays) {
		final StudentAttRepotDto reportDto = new StudentAttRepotDto();
		reportDto.setCid(student.getCustomer().getCid());
		reportDto.setId(student.getId());
		reportDto.setMobileNumber(student.getCustomer().getMobileNumber());
		reportDto.setStudentName(student.getCustomer().getName());
		reportDto.setLocation(student.getCustomer().getLocation());
		reportDto.setBillNumber(student.getBillNumber());
		final List<Transaction> transactions = transactionRepositoryImpl.findAllBycustomer(student.getCustomer());
		reportDto.setAmount(transactions.stream().mapToDouble(Transaction::getAmount).sum());
		reportDto.setPaymentStatus(
				transactions.stream().map(Transaction::getPaymentStatus).collect(Collectors.joining(", ")));
		final List<StudentAttendance> attendances = studentAttendanceService.getAttendanceInfoByStudent(student);
		reportDto.setTotalAbsent(attendances.stream().filter(att -> !att.isAttendance()).count());
		reportDto.setTotalPresent(attendances.stream().filter(StudentAttendance::isAttendance).count());
		if (totalDays > 0) {
			reportDto.setAverage((reportDto.getTotalPresent() * 100) / totalDays);
		}
		return reportDto;
	}
}
