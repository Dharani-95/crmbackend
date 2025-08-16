package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.login360.dao.MockValidationInfoRepositoryImpl;
import com.login360.dao.StudentMockValidationRespositoryImpl;
import com.login360.dto.MockValidationDto;
import com.login360.dto.MockValidationReportDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.Batches;
import com.login360.model.MockValidationInfo;
import com.login360.model.StudentMockValidation;
import com.login360.services.BatchesService;
import com.login360.services.MockValidationReportService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MockValidationReportServiceImpl implements MockValidationReportService {

	private final MockValidationInfoRepositoryImpl mockValidationInfoRepositoryImpl;
	private final StudentMockValidationRespositoryImpl studentMockValidationRespositoryImpl;
	private final BatchesService batchesService;
	private final StudentOnboardServiceImpl studentOnboardServiceImpl;

	public MockValidationReportServiceImpl(MockValidationInfoRepositoryImpl mockValidationInfoRepositoryImpl,
			StudentMockValidationRespositoryImpl studentMockValidationRespositoryImpl, BatchesService batchesService,
			StudentOnboardServiceImpl studentOnboardServiceImpl) {
		this.studentMockValidationRespositoryImpl = studentMockValidationRespositoryImpl;
		this.mockValidationInfoRepositoryImpl = mockValidationInfoRepositoryImpl;
		this.batchesService = batchesService;
		this.studentOnboardServiceImpl = studentOnboardServiceImpl;
	}

	@Transactional(rollbackFor = CustomRuntimeException.class)
	@Override
	public boolean saveValidationReport(MockValidationReportDto validationReportDto) {
		log.info("saveMockValidationReport with report: {}", validationReportDto.getValidationDate());
		try {
			final MockValidationInfo validationInfo = new MockValidationInfo();
			validationInfo.setId(validationReportDto.getId());
			validationInfo.setBatch(batchesService.getBatch(validationReportDto.getBatchId()));
			validationInfo.setTotalMarks(validationReportDto.getTotalMarks());
			validationInfo.setValidationDate(validationReportDto.getValidationDate());
			final MockValidationInfo savedInfo = mockValidationInfoRepositoryImpl.save(validationInfo);
			saveStudentMarks(savedInfo, validationReportDto.getValidationMarks());
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
			return false;
		}
	}

	private void saveStudentMarks(MockValidationInfo savedInfo, List<MockValidationDto> validationMarks) {
		log.info("saveStudentMarks");
		try {
			studentMockValidationRespositoryImpl.deleteByvalidationInfo(savedInfo);
			validationMarks.forEach(studentMark -> {
				final StudentMockValidation studentValidation = new StudentMockValidation();
				studentValidation.setBatch(savedInfo.getBatch());
				studentValidation.setInterviewMark(studentMark.getInterviewMark());
				studentValidation.setCommunicationMark(studentMark.getCommunicationMark());
				studentValidation.setValidationInfo(savedInfo);
				studentValidation.setStudentOnboard(studentOnboardServiceImpl.getStudentOnboard(studentMark.getId()));
				studentMockValidationRespositoryImpl.save(studentValidation);
			});
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}

	}

	@Override
	@Transactional(readOnly = true)
	public List<MockValidationReportDto> getValidationReport(long batchId) {
		try {
			final Batches batch = batchesService.getBatch(batchId);
			final List<MockValidationInfo> validationInfos = mockValidationInfoRepositoryImpl
					.findByBatchOrderByValidationDateDesc(batch);
			return validationInfos.stream().map(this::convertToValidationReportDto).toList();
		} catch (Exception e) {
			log.error(e.getMessage());
			return Collections.emptyList();
		}
	}

	private MockValidationReportDto convertToValidationReportDto(MockValidationInfo validationInfo) {
		final MockValidationReportDto validationReportDto = new MockValidationReportDto();
		validationReportDto.setId(validationInfo.getId());
		validationReportDto.setBatchId(validationInfo.getBatch().getId());
		validationReportDto.setBatchName(validationInfo.getBatch().getTitle());
		validationReportDto.setValidationDate(validationInfo.getValidationDate());
		validationReportDto.setTotalMarks(validationInfo.getTotalMarks());
		validationReportDto.setValidationMarks(studentMockValidationRespositoryImpl.findByvalidationInfo(validationInfo)
				.stream().map(this::convertToValidationDto).toList());
		validationReportDto.setTotalAttend(
				validationReportDto.getValidationMarks().stream().filter(s -> s.getInterviewMark() > 0).count());
		validationReportDto.setTotalAbsent(
				validationReportDto.getValidationMarks().stream().filter(s -> s.getInterviewMark() == 0).count());
		return validationReportDto;

	}

	private MockValidationDto convertToValidationDto(StudentMockValidation studentValidation) {
		return new MockValidationDto(studentValidation.getStudentOnboard().getId(),
				studentValidation.getStudentOnboard().getCustomer().getName(), studentValidation.getInterviewMark(),
				studentValidation.getCommunicationMark());
	}

}
