package com.login360.services.impl;

import java.util.ArrayList;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.LeadsRepositoryImpl;
import com.login360.dto.LeadsDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Leads;
import com.login360.services.LeadsService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LeadsServiceImpl implements LeadsService {

	private final ModelMapper modelMapper;
	private final LeadsRepositoryImpl leadsRepositoryImpl;

	public LeadsServiceImpl(ModelMapper modelMapper, LeadsRepositoryImpl leadsRepositoryImpl) {
		this.modelMapper = modelMapper;
		this.leadsRepositoryImpl = leadsRepositoryImpl;
	}

	@Override
	public Leads saveOrUpdateLeads(LeadsDto leadsDto) {
		log.info("saveOrUpdateLeads");
		try {
			final Leads leads = modelMapper.map(leadsDto, Leads.class);
			leads.setCode(leads.getCode().toUpperCase());
			return leadsRepositoryImpl.save(leads);
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.LEADS_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<LeadsDto> getAllLeads() {
		log.info("getAllLeads");
		try {
			return leadsRepositoryImpl.findAllByOrderByIdDesc().stream()
					.map(leads -> modelMapper.map(leads, LeadsDto.class)).toList();
		} catch (Exception e) {
			log.error(e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<LeadsDto> getActiveLeads() {
		log.info("getActiveLeads");
		try {
			return leadsRepositoryImpl.findAllByActive(true).stream()
					.map(leads -> modelMapper.map(leads, LeadsDto.class)).toList();
		} catch (Exception e) {
			log.error(e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Leads getLead(String code) {
		log.info("getLead");
		log.debug("getLead code {}", code);
		try {
			Leads lead = leadsRepositoryImpl.findByCode(code);
			if (lead == null)
				throw new RecordNotFoundException(ExceptionMessageUtil.LEAD_NOT_FOUND);
			return lead;
		} catch (Exception e) {
			log.error(e.getMessage());
			if (e instanceof RecordNotFoundException)
				throw new CustomRuntimeException(e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}
}
