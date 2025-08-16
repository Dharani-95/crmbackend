package com.login360.services.impl;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.RemainderRepositoryImpl;
import com.login360.dto.RemainderDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordAlreadyExsistException;
import com.login360.model.Customers;
import com.login360.model.Remainder;
import com.login360.services.AppUserServices;
import com.login360.services.CustomerService;
import com.login360.services.RemainderService;
import com.login360.util.ConstUtil;
import com.login360.util.DateUtil;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RemainderServiceImpl implements RemainderService {

	private final RemainderRepositoryImpl remainderRepositoryImpl;
	private final CustomerService customerService;
	private final AppUserServices appUserServices;

	public RemainderServiceImpl(RemainderRepositoryImpl remainderRepositoryImpl, CustomerService customerService,
			AppUserServices appUserServices) {
		this.remainderRepositoryImpl = remainderRepositoryImpl;
		this.customerService = customerService;
		this.appUserServices = appUserServices;
	}

	@Override
	public Remainder saveOrUpdateRemainder(RemainderDto remainderDto) {
		log.info("saveOrUpdateRemainder with id {}", remainderDto.getId());
		try {
			final Remainder remainder = new Remainder();
			final Customers customer = customerService.getCustomer(remainderDto.getCid());
			final Remainder existingRemainder = remainderRepositoryImpl
					.findByrDateAndCustomer(remainderDto.getRemainderDate(), customer);
			if (remainderDto.getId() == 0 && existingRemainder != null
					&& existingRemainder.getStatus().equalsIgnoreCase(ConstUtil.PENDING)) {
				throw new RecordAlreadyExsistException(ExceptionMessageUtil.REMAINDER_ALREADY_PRESENT);
			}
			remainder.setCustomer(customer);
			remainder.setDescription(remainderDto.getDescription());
			remainder.setRDate(remainderDto.getRemainderDate());
			remainder.setStatus(remainderDto.getStatus());
			remainder.setAssignee(appUserServices.getAppUserById(remainderDto.getUid()));
			remainder.setId(remainderDto.getId());
			return remainderRepositoryImpl.save(remainder);
		} catch (RecordAlreadyExsistException e) {
			log.error("Remainder already exists: {}", e.getMessage());
			throw new CustomRuntimeException(e.getMessage());
		} catch (Exception e) {
			log.error("Error saving/updating remainder: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.REMAINDER_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<RemainderDto> getAllRemainderByToday() {
		log.info("Fetching all reminders for today");
		try {
			final List<Remainder> reminders = remainderRepositoryImpl.findByrDateOrStatus(DateUtil.currentDate(),
					ConstUtil.PENDING);
			return reminders.stream().map(this::frameReminder) // Transform to DTO
					.filter(this::isReminderDueToday).toList();
		} catch (Exception e) {
			log.error("Error fetching all reminders for today: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private boolean isReminderDueToday(RemainderDto remainderDto) {
		return DateUtil.converStringToDate(remainderDto.getRemainderDate())
				.compareTo(DateUtil.converStringToDate(DateUtil.currentDate())) <= 0;
	}

	private RemainderDto frameReminder(Remainder remainder) {
		final RemainderDto remainderDto = new RemainderDto();
		remainderDto.setId(remainder.getId());
		remainderDto.setCustomerName(remainder.getCustomer().getName());
		remainderDto.setMobileNumber(remainder.getCustomer().getMobileNumber());
		remainderDto.setDescription(remainder.getDescription());
		remainderDto.setRemainderDate(remainder.getRDate());
		remainderDto.setStatus(remainder.getStatus());
		remainderDto.setCreateDate(formatDate(remainder.getCreationDate()));
		remainderDto.setUpdateDate(formatDate(remainder.getLastModifiedDate()));
		remainderDto.setCreateBy(remainder.getCreatedBy());
		remainderDto.setUpdateBy(remainder.getLastModifiedBy());
		remainderDto.setLastModifyDate(formatDate(remainder.getLastModifiedDate()));
		remainderDto.setCid(remainder.getCustomer().getCid());
		remainderDto.setPriority(remainder.getCustomer().getPriority());
		if (remainder.getAssignee() != null) {
			remainderDto.setUid(remainder.getAssignee().getUid());
			remainderDto.setAssignee(remainder.getAssignee().getUsername());
			remainderDto.setColor(remainder.getAssignee().getColor());
		}
		return remainderDto;
	}

	private String formatDate(java.util.Date date) {
		return date != null ? DateUtil.formatStringDate(date) : null;
	}

	@Override
	@Transactional(readOnly = true)
	public List<RemainderDto> getAllRemainder() {
		log.info("Fetching all reminders");
		try {
			final List<Remainder> reminders = remainderRepositoryImpl.findByrDateOrStatus(DateUtil.currentDate(),
					ConstUtil.PENDING);
			return reminders.stream().map(this::frameReminder) // Transform to DTO
					.filter(this::isReminderDueToday) // Filter based on your logic
					.toList();
		} catch (Exception e) {
			log.error("Error fetching all reminders: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	public boolean deleteRemainder(long id) {
		log.info("Deleting remainder with id {}", id);
		try {
			remainderRepositoryImpl.deleteById(id);
			return true;
		} catch (Exception e) {
			log.error("Error deleting remainder with id {}: {}", id, e.getMessage());
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<RemainderDto> getAllRemainderByTodayUser(String uid) {
		log.info("Fetching all reminders for today");
		try {
			final List<Remainder> reminders = remainderRepositoryImpl.findByrDateOrStatus(DateUtil.currentDate(),
					ConstUtil.PENDING);
			return reminders.stream().filter(s -> s.getAssignee().getUid().equals(uid)).map(this::frameReminder)
					.filter(this::isReminderDueToday).toList();
		} catch (Exception e) {
			log.error("Error fetching all reminders for today: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	public Remainder updateStatus(long id, String status) {
		log.info("updateStatus");
		try {
			final Optional<Remainder> remainder = remainderRepositoryImpl.findById(id);
			if (remainder.isPresent()) {
				remainder.get().setStatus(status);
				return remainderRepositoryImpl.save(remainder.get());
			}
			throw new CustomRuntimeException("Unable to updated");
		} catch (Exception e) {
			log.error(e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.REMAINDER_SAVE_FAILED);
		}
	}
}
