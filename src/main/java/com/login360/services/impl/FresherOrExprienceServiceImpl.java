package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.FresherOrExprienceRepositoryImpl;
import com.login360.dto.FresherOrExprienceDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.FresherOrExprience;
import com.login360.services.FresherOrExprienceService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FresherOrExprienceServiceImpl implements FresherOrExprienceService {

	private final ModelMapper modelMapper;
	private final FresherOrExprienceRepositoryImpl fresherOrExprienceRepositoryImpl;

	public FresherOrExprienceServiceImpl(ModelMapper modelMapper,
			FresherOrExprienceRepositoryImpl fresherOrExprienceRepositoryImpl) {
		this.modelMapper = modelMapper;
		this.fresherOrExprienceRepositoryImpl = fresherOrExprienceRepositoryImpl;
	}

	@Override
	public FresherOrExprience saveOrUpdateFresherOrExprience(FresherOrExprienceDto fresherOrExprienceDto) {
		log.info("saveOrUpdateFresherOrExprience");
		try {
			final FresherOrExprience fresherOrExprience = modelMapper.map(fresherOrExprienceDto,
					FresherOrExprience.class);
			fresherOrExprience.setCode(fresherOrExprienceDto.getCode().toUpperCase());
			return fresherOrExprienceRepositoryImpl.save(fresherOrExprience);
		} catch (RecordNotFoundException e) {
			log.error("Record not found: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error while saving/updating fresher or experience: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.FRESHER_OR_EXPRIENCE_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<FresherOrExprienceDto> getAllFresherOrExprience() {
		log.info("getAllFresherOrExprience");
		try {
			return fresherOrExprienceRepositoryImpl.findAllByOrderByIdDesc().stream().map(this::mapToDto).toList();
		} catch (Exception e) {
			log.error("Error while fetching all fresher or experience records: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<FresherOrExprienceDto> getActiveFresherOrExprience() {
		log.info("getActiveFresherOrExprience");
		try {
			return fresherOrExprienceRepositoryImpl.findAllByActive(true).stream().map(this::mapToDto).toList();
		} catch (Exception e) {
			log.error("Error while fetching active fresher or experience records: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public FresherOrExprience getFresherOrExprience(String code) {
		log.info("getFresherOrExprience");
		log.debug("FresherOrExprience code {}", code);
		try {
			final FresherOrExprience fresherOrExprience = fresherOrExprienceRepositoryImpl.findByCode(code);
			if (fresherOrExprience == null) {
				throw new RecordNotFoundException(ExceptionMessageUtil.FRESHER_OR_EXPRIENCE_NOT_FOUND);
			}
			return fresherOrExprience;
		} catch (RecordNotFoundException e) {
			log.error("FresherOrExprience record not found: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error while fetching fresher or experience record: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	private FresherOrExprienceDto mapToDto(FresherOrExprience fresherOrExprience) {
		final FresherOrExprienceDto fresherOrExprienceDto = new FresherOrExprienceDto();
		fresherOrExprienceDto.setCode(fresherOrExprience.getCode());
		fresherOrExprienceDto.setDescription(fresherOrExprience.getDescription());
		fresherOrExprienceDto.setActive(fresherOrExprience.isActive());
		fresherOrExprienceDto.setName(fresherOrExprience.getName());
		fresherOrExprienceDto.setId(fresherOrExprience.getId());
		return fresherOrExprienceDto;
	}
}
