package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.login360.dao.StudentValidationRespositoryImpl;
import com.login360.dao.ValidationInfoRepositoryImpl;
import com.login360.dto.ValidationReportDto;
import com.login360.dto.ValidationsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.Batches;
import com.login360.model.StudentValidation;
import com.login360.model.ValidationInfo;
import com.login360.services.BatchesService;
import com.login360.services.ValidationReportService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class ValidationReportServiceImpl implements ValidationReportService {

	private final ValidationInfoRepositoryImpl validationInfoRepositoryImpl;
	private final StudentValidationRespositoryImpl studentValidationRespositoryImpl;
	private final BatchesService batchesService;
	private final StudentOnboardServiceImpl studentOnboardServiceImpl;

	public ValidationReportServiceImpl(ValidationInfoRepositoryImpl validationInfoRepositoryImpl,
			StudentValidationRespositoryImpl studentValidationRespositoryImpl, BatchesService batchesService,
			StudentOnboardServiceImpl studentOnboardServiceImpl) {
		this.studentValidationRespositoryImpl = studentValidationRespositoryImpl;
		this.validationInfoRepositoryImpl = validationInfoRepositoryImpl;
		this.batchesService = batchesService;
		this.studentOnboardServiceImpl = studentOnboardServiceImpl;
	}

	@Transactional(rollbackFor = CustomRuntimeException.class)
	@Override
	public boolean saveValidationReport(ValidationReportDto validationReportDto) {
		log.info("saveValidationReport with report: {}", validationReportDto.getValidationDate());
		try {
			final ValidationInfo validationInfo = new ValidationInfo();
			validationInfo.setId(validationReportDto.getId());
			validationInfo.setBatch(batchesService.getBatch(validationReportDto.getBatchId()));
			validationInfo.setTotalMarks(validationReportDto.getTotalMarks());
			validationInfo.setValidationDate(validationReportDto.getValidationDate());
			final ValidationInfo savedInfo = validationInfoRepositoryImpl.save(validationInfo);
			saveStudentMarks(savedInfo, validationReportDto.getValidationMarks());
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
			return false;
		}
	}

	private void saveStudentMarks(ValidationInfo savedInfo, List<ValidationsDto> validationMarks) {
		log.info("saveStudentMarks");
		try {
			studentValidationRespositoryImpl.deleteByvalidationInfo(savedInfo);
			validationMarks.forEach(studentMark -> {
				final StudentValidation studentValidation = new StudentValidation();
				studentValidation.setBatch(savedInfo.getBatch());
				studentValidation.setMarks(studentMark.getMark());
				studentValidation.setValidationInfo(savedInfo);
				studentValidation.setStudentOnboard(studentOnboardServiceImpl.getStudentOnboard(studentMark.getId()));
				studentValidationRespositoryImpl.save(studentValidation);
			});
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public List<ValidationReportDto> getValidationReport(long batchId) {
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final List<ValidationInfo> validationInfos = validationInfoRepositoryImpl
					.findByBatchOrderByValidationDateDesc(batch);
			return validationInfos.stream().map(this::convertToValidationReportDto).toList();
		} catch (Exception e) {
			log.error(e.getMessage());
			return Collections.emptyList();
		}
	}

	private ValidationReportDto convertToValidationReportDto(ValidationInfo validationInfo) {
		final ValidationReportDto validationReportDto = new ValidationReportDto();
		validationReportDto.setId(validationInfo.getId());
		validationReportDto.setBatchId(validationInfo.getBatch().getId());
		validationReportDto.setBatchName(validationInfo.getBatch().getTitle());
		validationReportDto.setValidationDate(validationInfo.getValidationDate());
		validationReportDto.setTotalMarks(validationInfo.getTotalMarks());
		validationReportDto.setValidationMarks(studentValidationRespositoryImpl.findByvalidationInfo(validationInfo)
				.stream().map(this::convertToValidationDto).toList());
		validationReportDto
				.setTotalAttend(validationReportDto.getValidationMarks().stream().filter(s -> s.getMark() > 0).count());
		validationReportDto.setTotalAbsent(
				validationReportDto.getValidationMarks().stream().filter(s -> s.getMark() == 0).count());
		return validationReportDto;

	}

	private ValidationsDto convertToValidationDto(StudentValidation studentValidation) {
		return new ValidationsDto(studentValidation.getStudentOnboard().getId(),
				studentValidation.getStudentOnboard().getCustomer().getName(), studentValidation.getMarks());
	}

}
