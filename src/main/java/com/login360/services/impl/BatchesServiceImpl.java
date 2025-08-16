package com.login360.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 
import com.login360.dao.BatchesRepositoryImpl;
import com.login360.dao.BranchRepositoryImpl;
import com.login360.dao.StudentAttendanceInfoRepositoryImpl;
import com.login360.dao.StudentOnboardRepositoryImpl;
import com.login360.dao.SyllabusTopicsRepositoryImpl;
import com.login360.dto.BatchesDto;
import com.login360.dto.SyllabusTopicsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.AppUsers;
import com.login360.model.Batches;
import com.login360.model.Branch;
import com.login360.model.Courses;
import com.login360.model.StudentAttendanceInfo;
import com.login360.model.SyllabusTopics;
import com.login360.services.AppUserServices;
import com.login360.services.BatchesService;
import com.login360.services.CoursesService;
import com.login360.services.SyllabusService;
import com.login360.util.ConstUtil;
import com.login360.util.DateUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BatchesServiceImpl implements BatchesService {

	private final BatchesRepositoryImpl batchesRepositoryImpl;
	private final AppUserServices appUserServices;
	private final CoursesService coursesService;
	private final SyllabusService syllabusService;
	private final SyllabusTopicsRepositoryImpl syllabusTopicsRepositoryImpl;
	private final StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl;
	private final StudentOnboardRepositoryImpl studentOnboardRepositoryImpl;
	private final BranchRepositoryImpl branchRepositoryImpl;

	public BatchesServiceImpl(BatchesRepositoryImpl batchesRepositoryImpl, AppUserServices appUserServices,
			CoursesService coursesService, SyllabusService syllabusService,
			SyllabusTopicsRepositoryImpl syllabusTopicsRepositoryImpl,
			StudentAttendanceInfoRepositoryImpl studentAttendanceInfoRepositoryImpl,
			StudentOnboardRepositoryImpl studentOnboardRepositoryImpl, BranchRepositoryImpl branchRepositoryImpl) {
		this.batchesRepositoryImpl = batchesRepositoryImpl;
		this.appUserServices = appUserServices;
		this.coursesService = coursesService;
		this.syllabusService = syllabusService;
		this.syllabusTopicsRepositoryImpl = syllabusTopicsRepositoryImpl;
		this.studentAttendanceInfoRepositoryImpl = studentAttendanceInfoRepositoryImpl;
		this.studentOnboardRepositoryImpl = studentOnboardRepositoryImpl;
		this.branchRepositoryImpl = branchRepositoryImpl;
	}

	@Override
	public Batches saveOrUpdateBatch(BatchesDto batchesDto) {
		log.info("saveOrUpdateBatch");
		try {
			if (batchesDto == null) {
				log.error("BatchesDto is null");
				throw new CustomRuntimeException("Invalid batch data provided.");
			}
			if (batchesDto.getCourseCode() == null || batchesDto.getTrainnerId() == null) {
				log.error("Missing required information: Course Code or Trainer ID");
				throw new CustomRuntimeException("Missing required batch information.");
			}
			final Batches batches = new Batches();
			batches.setId(batchesDto.getId());
			batches.setAltTrainner(appUserServices.getAppUserById(batchesDto.getAltTrainnerId()));
			batches.setCourse(coursesService.getCource(batchesDto.getCourseCode()));
			batches.setSyllabus(syllabusService.getSyllabus(batchesDto.getSyllabusId()));
			batches.setReporting(appUserServices.getAppUserById(batchesDto.getReportingId()));
			batches.setTrainner(appUserServices.getAppUserById(batchesDto.getTrainnerId()));
			final Branch branch = branchRepositoryImpl.findByBranchCode(batchesDto.getBranchCode());
			batches.setBranch(branch);
			batches.setDescription(batchesDto.getDescription());
			batches.setEndDate(batchesDto.getEndDate());
			batches.setScheduleTime(batchesDto.getScheduleTime());
			batches.setStartDate(batchesDto.getStartDate());
			batches.setTitle(batchesDto.getTitle());
			batches.setClassType(batchesDto.getClassType());
			batches.setStatus(batchesDto.getStatus());
			batches.setHallNo(batchesDto.getHallNo());
			return batchesRepositoryImpl.save(batches);
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error occurred while saving/updating batch: {}", e.getMessage());
			throw new CustomRuntimeException("Failed to save or update batch.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getAllBatchDetails() {
		log.info("Fetching all batch details.");
		try {
			final List<Batches> batches = batchesRepositoryImpl.findAllByOrderByIdDesc();
			if (batches.isEmpty()) {
				log.info("No batches found.");
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (DataAccessException dae) {
			log.error("Database access error while fetching batch details: {}", dae.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DATABASE_ERROR);
		} catch (Exception e) {
			log.error("Unexpected error while fetching batch details: {}", e.getMessage());
			throw new CustomRuntimeException("An error occurred while fetching batch details.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getBatchesByStatus(String status) {
		log.debug("Fetching batches by status: {}", status);
		try {
			final List<Batches> batches = batchesRepositoryImpl.findBystatus(status);
			if (batches.isEmpty()) {
				log.info("No batches found with status: {}", status);
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (DataAccessException dae) {
			log.error("Database error while fetching batches with status {}: {}", status, dae.getMessage());
			throw new CustomRuntimeException("Database access error. Please try again later.");
		} catch (Exception e) {
			log.error("Unexpected error while fetching batches with status {}: {}", status, e.getMessage());
			throw new CustomRuntimeException("An error occurred while fetching batches with status: " + status);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getBatchesByCourse(String courseCode) {
		log.debug("Fetching batches by course code: {}", courseCode);
		try {
			final Courses course = coursesService.getCource(courseCode);
			if (course == null) {
				log.warn("No course found with code: {}", courseCode);
				return new ArrayList<>();
			}
			final List<Batches> batches = batchesRepositoryImpl.findAllByStatusNot(ConstUtil.CLOSED);
			if (batches.isEmpty()) {
				log.info("No active batches found for course: {}", courseCode);
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (DataAccessException dae) {
			log.error("Database error while fetching batches for course {}: {}", courseCode, dae.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DATABASE_ERROR);

		} catch (Exception e) {
			log.error("Unexpected error while fetching batches for course {}: {}", courseCode, e.getMessage());
			throw new CustomRuntimeException("An error occurred while fetching batches for course: " + courseCode);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getBatchesByStatusAndCourse(String status, String courseCode) {
		log.debug("Fetching batches by status {} and course code {}", status, courseCode);
		try {
			final Courses course = coursesService.getCource(courseCode);
			if (course == null) {
				log.warn("No course found with code: {}", courseCode);
				return new ArrayList<>(); // Return an empty list if the course doesn't exist
			}
			final List<Batches> batches = batchesRepositoryImpl.findBystatusAndCourse(status, course);
			if (batches.isEmpty()) {
				log.info("No batches found for status {} and course code {}", status, courseCode);
			}
			return batches.stream().map(this::frameBatchResponse).toList();

		} catch (DataAccessException dae) {
			log.error("Database error while fetching batches for status {} and course {}: {}", status, courseCode,
					dae.getMessage());
			throw new CustomRuntimeException("Database access error. Please try again later.");

		} catch (Exception e) {
			log.error("Unexpected error while fetching batches for status {} and course {}: {}", status, courseCode,
					e.getMessage());
			throw new CustomRuntimeException(
					"An error occurred while fetching batches for status: " + status + " and course: " + courseCode);
		}
	}

	@Override
	public BatchesDto frameBatchResponse(Batches batch) {
		final BatchesDto batchesDto = new BatchesDto();
		batchesDto.setId(batch.getId());
		batchesDto.setDescription(batch.getDescription());
		batchesDto.setEndDate(batch.getEndDate());
		batchesDto.setScheduleTime(batch.getScheduleTime());
		batchesDto.setStartDate(batch.getStartDate());
		batchesDto.setTitle(batch.getTitle());
		batchesDto.setClassType(batch.getClassType());
		batchesDto.setHallNo(batch.getHallNo());
		batchesDto.setStatus(batch.getStatus());
		batchesDto.setStudentCount(studentOnboardRepositoryImpl.countBybatch(batch));
		if (batch.getCourse() != null) {
			batchesDto.setCourseCode(batch.getCourse().getCode());
			batchesDto.setCourseName(batch.getCourse().getName());
			batchesDto.setCourseProfile(batch.getCourse().getProfile());
		}
		setTrainerInfo(batchesDto, batch.getTrainner(), batch.getAltTrainner(), batch.getReporting());
		if (batch.getSyllabus() != null) {
			batchesDto.setSyllabusId(batch.getSyllabus().getId());
			batchesDto.setSyllabusName(batch.getSyllabus().getTitle());
		}
		if (batch.getBranch() != null) {
			batchesDto.setBranchCode(batch.getBranch().getBranchCode());
			batchesDto.setBranchName(batch.getBranch().getBranchName());
		}
		batchesDto.setProgress(getProgress(batch));
		return batchesDto;
	}

	private void setTrainerInfo(BatchesDto batchesDto, AppUsers trainer, AppUsers altTrainer, AppUsers reporting) {
		if (trainer != null) {
			batchesDto.setTrainnerId(trainer.getUid());
			batchesDto.setTrainnerName(trainer.getUsername());
			batchesDto.setColor(trainer.getColor());
		}
		if (altTrainer != null) {
			batchesDto.setAltTrainnerId(altTrainer.getUid());
			batchesDto.setAltTrainnerName(altTrainer.getUsername());
			batchesDto.setColor(altTrainer.getColor());
		}
		if (reporting != null) {
			batchesDto.setReportingId(reporting.getUid());
			batchesDto.setRepotingName(reporting.getUsername());
			batchesDto.setColor(reporting.getColor());
		}
	}

	@Transactional(readOnly = true)
	private int getProgress(Batches batches) {
		try {
			if (batches.getSyllabus() == null) {
				log.warn("No syllabus found for batch with ID: {}", batches.getId());
				return 0;
			}
			final List<SyllabusTopics> listTopics = syllabusTopicsRepositoryImpl.findBysyllabus(batches.getSyllabus());
			if (listTopics.isEmpty()) {
				log.warn("No syllabus topics found for batch with ID: {}", batches.getId());
				return 0;
			}
			final List<StudentAttendanceInfo> lisAttendanceInfos = studentAttendanceInfoRepositoryImpl
					.findBybatchAndStatus(batches, ConstUtil.COMPLETED);
			if (lisAttendanceInfos.isEmpty()) {
				log.warn("No completed attendance info found for batch with ID: {}", batches.getId());
				return 0;
			}
			final double totalEstimation = listTopics.stream().mapToDouble(SyllabusTopics::getEstimation).sum();
			final double completedSyllabus = lisAttendanceInfos.stream()
					.mapToDouble(attendance -> attendance.getSyllabusTopics().getEstimation()).sum();
			if (totalEstimation == 0) {
				log.warn("Total syllabus estimation is 0 for batch with ID: {}", batches.getId());
				return 0;
			}
			final double average = (completedSyllabus / totalEstimation) * 100;
			return (int) average;

		} catch (Exception e) {
			log.error("Error calculating progress for batch with ID: {}: {}", batches.getId(), e.getMessage());
			return 0;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Batches getBatch(Long id) {
		log.info("Fetching batch with ID: {}", id);
		try {
			final Batches batch = batchesRepositoryImpl.getById(id);
			if (batch == null) {
				log.warn("Batch with ID {} not found.", id);
				throw new CustomRuntimeException(ExceptionMessageUtil.BATCH_NOT_FOUND); // Specific message
			}
			return batch;
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error while fetching batch with ID {}: {}", id, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getBatchesByUid(String uid, String branchCode, String status) {
		log.info("Fetching batches for user with UID: {}", uid);
		try {
			final Branch branch = branchRepositoryImpl.findByBranchCode(branchCode);
			final AppUsers appUser = appUserServices.getAppUserById(uid);
			if (appUser == null) {
				log.warn("User with UID {} not found.", uid);
				throw new CustomRuntimeException(ExceptionMessageUtil.USER_NOT_FOUND);
			}
			final List<Batches> allRecords = batchesRepositoryImpl.findAllByBranchAndStatusOrderByIdDesc(branch,
					status);
			final List<Batches> batches = allRecords.stream()
					.filter(e -> e.getAltTrainner().getId() == appUser.getId()
							|| e.getTrainner().getId() == appUser.getId()
							|| e.getReporting().getId() == appUser.getId())
					.toList();
			if (batches.isEmpty()) {
				log.info("No batches found for user with UID: {}", uid);
				return new ArrayList<>();
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred while fetching batches for UID {}: {}", uid, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching batches for UID {}: {}", uid, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<SyllabusTopicsDto> getBatchesBySyllabusTopic(long batchId) {
		log.info("Fetching syllabus topics for batch with ID: {}", batchId);
		try {
			final Batches batches = getBatch(batchId);
			if (batches == null) {
				log.warn("Batch with ID {} not found.", batchId);
				throw new CustomRuntimeException(ExceptionMessageUtil.BATCH_NOT_FOUND);
			}
			if (batches.getSyllabus() == null) {
				log.warn("No syllabus found for batch with ID {}", batchId);
				return new ArrayList<>();
			}
			return syllabusService.getAllTopicsBySyllabus(batches.getSyllabus().getId());
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred while fetching syllabus topics for batch ID {}: {}", batchId,
					e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching syllabus topics for batch ID {}: {}", batchId,
					e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	public boolean deleteBatch(long id) {
		log.info("Attempting to delete batch with ID: {}", id);
		try {
			final Batches batches = getBatch(id);
			if (batches == null) {
				log.warn("Batch with ID {} not found.", id);
				throw new CustomRuntimeException(ExceptionMessageUtil.BATCH_NOT_FOUND);
			}
			studentOnboardRepositoryImpl.deleteBybatch(batches);
			log.info("Successfully deleted student onboard records for batch with ID: {}", id);
			batchesRepositoryImpl.deleteById(id);
			log.info("Successfully deleted batch with ID: {}", id);
			return true;
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred while deleting batch with ID {}: {}", id, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error occurred while deleting batch with ID {}: {}", id, e.getMessage());
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getCurrentMonth() {
		log.info("getNextUpcoming");
		try {
			final String currentMonth = DateUtil.currentMonth();
			final List<Batches> batches = batchesRepositoryImpl.findAllByStartDateContains(currentMonth);
			if (batches.isEmpty()) {
				log.info("No batches found.");
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (DataAccessException dae) {
			log.error("Database access error while fetching batch details: {}", dae.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DATABASE_ERROR);
		} catch (Exception e) {
			log.error("Unexpected error while fetching batch details: {}", e.getMessage());
			throw new CustomRuntimeException("An error occurred while fetching batch details.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getNextUpcoming() {
		log.info("getNextUpcoming");
		try {
			final String nextMonth = DateUtil.nextMonthAndYear();
			final List<Batches> batches = batchesRepositoryImpl.findAllByStartDateContains(nextMonth);
			if (batches.isEmpty()) {
				log.info("No batches found.");
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (DataAccessException dae) {
			log.error("Database access error while fetching batch details: {}", dae.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DATABASE_ERROR);
		} catch (Exception e) {
			log.error("Unexpected error while fetching batch details: {}", e.getMessage());
			throw new CustomRuntimeException("An error occurred while fetching batch details.");
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BatchesDto> getAllBatchDetails(String branchCode, String status) {
		log.info("Fetching batches for user with branchCode: {}", branchCode);
		try {
			final Branch branch = branchRepositoryImpl.findByBranchCode(branchCode);
			final List<Batches> batches = batchesRepositoryImpl.findAllByBranchAndStatusOrderByIdDesc(branch, status);
			if (batches.isEmpty()) {
				log.info("No batches found for user with branchCode: {}", branchCode);
				return new ArrayList<>();
			}
			return batches.stream().map(this::frameBatchResponse).toList();
		} catch (CustomRuntimeException e) {
			log.error("Custom error occurred while fetching batches for UID {}: {}", branchCode, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching batches for UID {}: {}", branchCode, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

}
