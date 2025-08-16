package com.login360.services.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.StudentAttendanceInfoRepositoryImpl;
import com.login360.dao.StudentAttendanceRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dto.StudentOnboardDto;
import com.login360.dto.StudentOnboardResponseDto;
import com.login360.dto.StudentOnboardUpdateDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.InvalidDataException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Batches;
import com.login360.model.Customers;
import com.login360.model.StudentAttendance;
import com.login360.model.StudentOnboard;
import com.login360.services.BatchesService;
import com.login360.services.CustomerService;
import com.login360.services.StudentOnboardService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class StudentOnboardServiceImpl implements StudentOnboardService {

	private final CustomerService customerService;
	private final BatchesService batchesService;
	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;
	private final StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl;
	private final StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl;

	// Constructor-based Dependency Injection

	public StudentOnboardServiceImpl(CustomerService customerService, BatchesService batchesService,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl,
			StudentAttendanceRepositoryImpl studentAttendanceRepositoryImpl,
			StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl) {
		this.customerService = customerService;
		this.batchesService = batchesService;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.studentAttendanceRepositoryImpl = studentAttendanceRepositoryImpl;
		this.studentAttendanceInfoRepositoryImpl = studentAttendanceInfoRepositoryImpl;
	}

	@Override
	public StudentOnboard updateBatch(StudentOnboardUpdateDto studentOnboardUpdateDto) {
		log.info("Updating student onboard with new batch.");
		try {
			StudentOnboard studentOnboard = studentOnboardRepositoryImpl.getById(studentOnboardUpdateDto.getId());
			studentOnboard.setBatch(batchesService.getBatch(studentOnboardUpdateDto.getBatchId()));
			return studentOnboardRepositoryImpl.save(studentOnboard);
		} catch (RecordNotFoundException e) {
			log.error("Student not found: {}", e.getMessage());
			throw e; // Re-throw as it’s a business case
		} catch (Exception e) {
			log.error("Error while updating batch for student: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.STUDENT_NOT_ONBOARDED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public StudentOnboard getStudentOnboard(long id) {
		log.info("Fetching student onboard details for id: {}", id);
		try {
			StudentOnboard studentOnboard = studentOnboardRepositoryImpl.getById(id);
			if (studentOnboard == null)
				throw new RecordNotFoundException(ExceptionMessageUtil.NOT_FOUND_STUDENT_ONBOARD);
			return studentOnboard;
		} catch (RecordNotFoundException e) {
			log.error("Student onboard not found: {}", e.getMessage());
			throw e; // Business case for not found exception
		} catch (Exception e) {
			log.error("Unexpected error while fetching student onboard: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public boolean onboardStudent(StudentOnboardDto studentOnboardDto) {
		log.info("Onboarding student with CID: {}", studentOnboardDto.getCid());
		try {
			final Customers customers = customerService.getCustomer(studentOnboardDto.getCid());
			if (!"JOIN".equalsIgnoreCase(customers.getStatus().getCode())) {
				throw new InvalidDataException(ExceptionMessageUtil.CUSTOMER_NOT_JOINED);
			}
			if (studentOnboardDto.getBillNo() == null || studentOnboardDto.getBillNo().isEmpty()) {
				throw new InvalidDataException(ExceptionMessageUtil.BILL_NUMBER_IS_REQUIRED);
			}
			final List<StudentOnboard> studentOnboardList = studentOnboardRepositoryImpl.findBycustomer(customers);
			if (studentOnboardList.isEmpty()) {
				studentOnboardDto.getBatches()
						.forEach(batchId -> saveStudentOnboard(customers, studentOnboardDto, batchId));
			} else {
				studentOnboardDto.getBatches().forEach(batchId -> {
					final Optional<StudentOnboard> checkOnBoard = studentOnboardList.stream()
							.filter(s -> s.getBatch().getId() == batchId).findAny();
					if (checkOnBoard.isPresent()) {
						final StudentOnboard present = checkOnBoard.get();
						present.setBillNumber(studentOnboardDto.getBillNo());
						studentOnboardRepositoryImpl.save(present);
					} else {
						saveStudentOnboard(customers, studentOnboardDto, batchId);
					}
				});
			}
			return true;
		} catch (InvalidDataException e) {
			log.error("Invalid data while onboarding student: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error during student onboarding: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.STUDENT_NOT_ONBOARDED);
		}
	}

	private void saveStudentOnboard(Customers customers, StudentOnboardDto studentOnboardDto, long batchId) {
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final StudentOnboard studentOnboard = new StudentOnboard();
			studentOnboard.setCourse(customers.getCourse());
			studentOnboard.setCustomer(customers);
			studentOnboard.setBillNumber(studentOnboardDto.getBillNo());
			studentOnboard.setBatch(batch);
			final StudentOnboard stuOnboard = studentOnboardRepositoryImpl.save(studentOnboard);
			studentAttendanceInfoRepositoryImpl.findBybatch(batch).forEach(info -> {
				final StudentAttendance studentAttendance = new StudentAttendance();
				studentAttendance.setAttendance(false);
				studentAttendance.setId(0);
				studentAttendance.setStudentAttendanceInfo(info);
				studentAttendance.setStudentOnboard(stuOnboard);
				studentAttendanceRepositoryImpl.save(studentAttendance);
			});
		} catch (Exception e) {
			log.error("Error while saving student onboard: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentOnboardResponseDto> getStudentOnboardResponse() {
		log.info("Fetching all student onboard responses");
		try {
			return studentOnboardRepositoryImpl.findAllByOrderByIdDesc().stream().map(this::frameResponse)
					.toList();
		} catch (Exception e) {
			log.error("Error while fetching student onboard responses : {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentOnboardResponseDto> getBatchByStudent(String cid) {
		log.info("Fetching all student onboard responses.");
		try {
			final Customers customers = customerService.getCustomer(cid);
			return studentOnboardRepositoryImpl.findBycustomer(customers).stream().map(this::frameResponse).toList();
		} catch (Exception e) {
			log.error("Error while fetching student onboard responses: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StudentOnboardResponseDto> getStudentByBatch(long batchId) {
		log.info("Fetching all student onboard responses.");
		try {
			final Batches batch = batchesService.getBatch(batchId);
			return studentOnboardRepositoryImpl.findBybatch(batch).stream().map(this::frameResponse)
					.sorted(Comparator.comparing(StudentOnboardResponseDto::getStudentName)).toList();
		} catch (Exception e) {
			log.error("Error while fetching student onboard responses: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	public StudentOnboardResponseDto frameResponse(StudentOnboard onboard) {
		final StudentOnboardResponseDto studentOnboardResponseDto = new StudentOnboardResponseDto();
		studentOnboardResponseDto.setId(onboard.getId());
		studentOnboardResponseDto.setBatchId(onboard.getBatch().getId());
		studentOnboardResponseDto.setAltTrainnerId(onboard.getBatch().getAltTrainner().getUid());
		studentOnboardResponseDto.setAltTrainnerName(onboard.getBatch().getAltTrainner().getUsername());
		studentOnboardResponseDto.setColor(onboard.getBatch().getAltTrainner().getColor());
		studentOnboardResponseDto.setBatchTitle(onboard.getBatch().getTitle());
		studentOnboardResponseDto.setCid(onboard.getCustomer().getCid());
		studentOnboardResponseDto.setCourseCode(onboard.getCourse().getCode());
		studentOnboardResponseDto.setCourseName(onboard.getCourse().getName());
		studentOnboardResponseDto.setEndDate(onboard.getBatch().getEndDate());
		studentOnboardResponseDto.setReportingId(onboard.getBatch().getReporting().getUid());
		studentOnboardResponseDto.setReportingName(onboard.getBatch().getReporting().getUsername());
		studentOnboardResponseDto.setColor(onboard.getBatch().getReporting().getColor());
		studentOnboardResponseDto.setScheduleTime(onboard.getBatch().getScheduleTime());
		studentOnboardResponseDto.setStartDate(onboard.getBatch().getStartDate());
		studentOnboardResponseDto.setStatus(onboard.getBatch().getStatus());
		studentOnboardResponseDto.setStudentName(onboard.getCustomer().getName());
		studentOnboardResponseDto.setTrainnerId(onboard.getBatch().getTrainner().getUid());
		studentOnboardResponseDto.setTrainnerName(onboard.getBatch().getTrainner().getUsername());
		studentOnboardResponseDto.setColor(onboard.getBatch().getTrainner().getColor());
		studentOnboardResponseDto.setBillNo(onboard.getBillNumber());
		studentOnboardResponseDto.setMobileNumber(onboard.getCustomer().getMobileNumber());
		return studentOnboardResponseDto;
	}

	@Override
	public boolean deleteStudentOnboard(long onboardId) {
		log.info("Deleting student onboard with id: {}", onboardId);
		try {
			final StudentOnboard studentOnboard = studentOnboardRepositoryImpl.getById(onboardId);
			studentAttendanceRepositoryImpl.deleteBystudentOnboard(studentOnboard);
			studentOnboardRepositoryImpl.deleteById(onboardId);
			return true;
		} catch (Exception e) {
			log.error("Error while deleting student onboard: {}", e.getMessage());
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public StudentOnboard getByStudentOnBoardId(Long id) {
		log.info("Fetching student onboard by id: {}", id);
		try {
			final StudentOnboard studentOnboard = studentOnboardRepositoryImpl.getById(id);
			if (studentOnboard == null) {
				throw new RecordNotFoundException(ExceptionMessageUtil.STATUS_NOT_FOUND);
			}
			return studentOnboard;
		} catch (Exception e) {
			log.error("Error while fetching student onboard by ID: {}", e.getMessage());
			if (e instanceof RecordNotFoundException) {
				throw e;
			}
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}
}
