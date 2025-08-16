package com.login360.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.StatusRepositoryImpl;
import com.login360.dto.StatusDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Status;
import com.login360.services.StatusService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class StatusServiceImpl implements StatusService {

	private final ModelMapper modelMapper;
	private final StatusRepositoryImpl statusRepositoryImpl;

	public StatusServiceImpl(ModelMapper modelMapper, StatusRepositoryImpl statusRepositoryImpl) {
		this.modelMapper = modelMapper;
		this.statusRepositoryImpl = statusRepositoryImpl;
	}

	@Override
	public Status saveOrUpdateStatus(StatusDto statusDto) {
		log.info("Saving or updating status: {}", statusDto.getCode());
		try {
			final Status status = modelMapper.map(statusDto, Status.class);
			status.setCode(statusDto.getCode().toUpperCase());
			return statusRepositoryImpl.save(status);
		} catch (Exception e) {
			log.error("Failed to save or update status: {}", statusDto.getCode(), e);
			throw new CustomRuntimeException(ExceptionMessageUtil.STATUS_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StatusDto> getActiveStatus() {
		log.info("Fetching active statuses");
		return fetchStatusesByActiveStatus(true);
	}

	@Override
	@Transactional(readOnly = true)
	public List<StatusDto> getAllByActiveAndOrder() {
		log.info("Fetching all active statuses ordered by series");
		try {
			return statusRepositoryImpl.findAllByActiveOrderBySeriesAsc(true).stream()
					.map(status -> modelMapper.map(status, StatusDto.class)).toList();
		} catch (Exception e) {
			log.error("Failed to fetch all active statuses ordered by series", e);
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<StatusDto> getAllStatus() {
		log.info("Fetching all statuses");
		return fetchStatusesByActiveStatus(null);
	}

	@Override
	@Transactional(readOnly = true)
	public List<Status> getStatus() {
		log.info("Fetching all statuses without mapping to DTO");
		try {
			return statusRepositoryImpl.findAllByOrderByIdDesc();
		} catch (Exception e) {
			log.error("Failed to fetch statuses", e);
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Status getByStatusCode(String statusCode) {
		log.info("Fetching status by code: {}", statusCode);
		try {
			final Status status = statusRepositoryImpl.findByCode(statusCode);
			if (status == null) {
				log.error("Status with code {} not found", statusCode);
				throw new RecordNotFoundException(ExceptionMessageUtil.STATUS_NOT_FOUND);
			}
			return status;
		} catch (RecordNotFoundException e) {
			log.error("Error fetching status by code: {}", statusCode, e);
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error fetching status by code: {}", statusCode, e);
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	private List<StatusDto> fetchStatusesByActiveStatus(Boolean isActive) {
		try {
			final List<Status> statuses;
			if (isActive != null) {
				statuses = statusRepositoryImpl.findAllByActive(isActive);
			} else {
				statuses = statusRepositoryImpl.findAllByOrderByIdDesc();
			}
			return statuses.stream().map(status -> modelMapper.map(status, StatusDto.class)).toList();
		} catch (Exception e) {
			log.error("Failed to fetch statuses", e);
			return new ArrayList<>();
		}
	}
}
