package com.login360.services.impl;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.FollowupRepositoryImpl;
import com.login360.dto.FollowupDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.AppUsers;
import com.login360.model.Customers;
import com.login360.model.Followup;
import com.login360.services.AppUserServices;
import com.login360.services.CustomerService;
import com.login360.services.FollowupService;
import com.login360.util.DateUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class FollowupServiceImpl implements FollowupService {

	private final FollowupRepositoryImpl followupRepositoryImpl;
	private final CustomerService customerService;
	private final AppUserServices appUserServices;

	final DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MMM-dd hh:mm a", Locale.ENGLISH);

	public FollowupServiceImpl(FollowupRepositoryImpl followupRepositoryImpl, CustomerService customerService,
			AppUserServices appUserServices) {
		this.followupRepositoryImpl = followupRepositoryImpl;
		this.customerService = customerService;
		this.appUserServices = appUserServices;
	}

	@Override
	public Followup saveOrUpdateFollowup(FollowupDto followupDto) {
		log.info("saveOrUpdateFollowup");
		try {
			final Customers customer = customerService.getCustomer(followupDto.getCid());
			final AppUsers assignee = appUserServices.getAppUserById(followupDto.getUid());
			final Followup followup = new Followup();
			followup.setId(followupDto.getId());
			followup.setCustomer(customer);
			followup.setFcontent(followupDto.getFcontent());
			followup.setFdate(followupDto.getFDate());
			followup.setAssignee(assignee);
			return followupRepositoryImpl.save(followup);
		} catch (RecordNotFoundException e) {
			log.error("Record not found: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error while saving/updating followup: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.FOLLOWUP_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<FollowupDto> getAllFollowupByCustomer(String cid) {
		log.info("getAllFollowupByCustomer");
		try {
			final Customers customer = customerService.getCustomer(cid);
			final List<Followup> followups = followupRepositoryImpl.findByCustomer(customer);
			return followups.stream().map(this::frameFollowup).map(f -> {
				f.setFormatedDate(LocalDateTime.parse(f.getFDate(), inputFormatter));
				return f;
			}).sorted(Comparator.comparing(FollowupDto::getFormatedDate).reversed()).toList();
		} catch (Exception e) {
			log.error("Error fetching followups by customer: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	public long todayFollowup() {
		log.info("todayFollowup");
		try {
			return followupRepositoryImpl.findByfdateStartingWith(DateUtil.currentDate()).size();
		} catch (Exception e) {
			log.error("Error fetching today's followups: {}", e.getMessage());
			return 0;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<FollowupDto> getTodayFollowupDetails() {
		log.info("getTodayFollowupDetails");
		try {
			return followupRepositoryImpl.findByfdateStartingWith(DateUtil.currentDate()).stream()
					.map(this::frameFollowup).toList();
		} catch (Exception e) {
			log.error("Error fetching today's followup details: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	public List<FollowupDto> followupUpdate() {
		log.info("followupUpdate");
		try {
			return followupRepositoryImpl.findByfdateStartingWith(DateUtil.currentDate()).stream()
					.map(this::frameFollowup).sorted(Comparator.comparing(FollowupDto::getId).reversed()).limit(5)
					.toList();
		} catch (Exception e) {
			log.error("Error fetching followup updates: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private FollowupDto frameFollowup(Followup followup) {
		try {
			final FollowupDto followupDto = new FollowupDto();
			followupDto.setId(followup.getId());
			followupDto.setCustomerName(followup.getCustomer().getName());
			followupDto.setFcontent(followup.getFcontent());
			followupDto.setFDate(followup.getFdate());
			followupDto.setUid(followup.getAssignee().getUid());
			followupDto.setCid(followup.getCustomer().getCid());
			followupDto.setAssigneeName(followup.getAssignee().getUsername());
			followupDto.setColor(followup.getAssignee().getColor());
			followupDto.setProfile(followup.getAssignee().getProfile());
			followupDto.setFollowupBy(followup.getCreatedBy());
			return followupDto;
		} catch (Exception e) {
			log.error("Error framing followup details: {}", e.getMessage());
			return new FollowupDto();
		}

	}
}
