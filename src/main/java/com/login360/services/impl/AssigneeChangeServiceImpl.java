package com.login360.services.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.AssigneeChangeRepositoryImpl;
import com.login360.dto.AssigneeChangeDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.model.AppUsers;
import com.login360.model.AssigneeChange;
import com.login360.services.AppUserServices;
import com.login360.services.AssigneeChangeService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class AssigneeChangeServiceImpl implements AssigneeChangeService {

	private final AppUserServices appUserServices;
	private final AssigneeChangeRepositoryImpl assigneeChangeRepositoryImpl;

	public AssigneeChangeServiceImpl(AppUserServices appUserServices,
			AssigneeChangeRepositoryImpl assigneeChangeRepositoryImpl) {
		this.appUserServices = appUserServices;
		this.assigneeChangeRepositoryImpl = assigneeChangeRepositoryImpl;
	}

	@Override
	public AssigneeChange saveOrUpdateAssigneeChange(AssigneeChangeDto assigneeChangeDto) {
		log.info("saveOrUpdateAssigneeChange");
		try {
			final AssigneeChange assigneeChange = new AssigneeChange();
			assigneeChange.setId(assigneeChangeDto.getId());
			assigneeChange.setAssignDate(assigneeChangeDto.getAssignDate());
			assigneeChange.setAssigneeFrom(appUserServices.getAppUserById(assigneeChangeDto.getAssigneeFrom()));
			assigneeChange.setAssigneeTo(appUserServices.getAppUserById(assigneeChangeDto.getAssigneeTo()));
			if (assigneeChangeDto.getStatus().size() > 1) {
				assigneeChange.setStatus(StringUtils.join(assigneeChangeDto.getStatus(), ","));
			} else if (assigneeChangeDto.getStatus().size() == 1) {
				assigneeChange.setStatus(assigneeChangeDto.getStatus().get(0));
			} else {
				assigneeChange.setStatus(null);
			}
			assigneeChange.setActive(assigneeChangeDto.isActive());
			return assigneeChangeRepositoryImpl.save(assigneeChange);
		} catch (DataAccessException e) {
			log.error("Database error occurred while saving or updating assignee change: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.ASSIGNEE_CHANGE_SAVE_FAILED);
		} catch (Exception e) {
			log.error("Unexpected error occurred while saving or updating assignee change: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.ASSIGNEE_CHANGE_SAVE_FAILED);
		}
	}
	
	

	@Override
	@Transactional(readOnly = true)
	public List<AssigneeChangeDto> getAllAssigneeChange() {
		log.info("getAllAssigneeChange");
		try {
			return assigneeChangeRepositoryImpl.findAll().stream().map(this::generateAssigneeChange).toList();
		} catch (DataAccessException e) {
			log.error("Database error occurred while fetching assignee changes: {}", e.getMessage());
			return new ArrayList<>();
		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching assignee changes: {}", e.getMessage());
			return new ArrayList<>();
		}
	}

	@Override
	public AssigneeChangeDto generateAssigneeChange(AssigneeChange assigneeChange) {
		final AssigneeChangeDto assigneeChangeDto = new AssigneeChangeDto();
		assigneeChangeDto.setId(assigneeChange.getId());
		assigneeChangeDto.setAssignDate(assigneeChange.getAssignDate());
		assigneeChangeDto.setAssigneeFrom(assigneeChange.getAssigneeFrom().getUid());
		assigneeChangeDto.setAssigneeFromName(assigneeChange.getAssigneeFrom().getUsername());
		assigneeChangeDto.setAssigneeTo(assigneeChange.getAssigneeTo().getUid());
		assigneeChangeDto.setAssigneeToName(assigneeChange.getAssigneeTo().getUsername());
		assigneeChangeDto.setColor(assigneeChange.getAssigneeFrom().getColor());
		assigneeChangeDto.setColor(assigneeChange.getAssigneeTo().getColor());
		assigneeChangeDto.setStatus(assigneeChange.getStatus() != null
				? new ArrayList<>(Arrays.asList(assigneeChange.getStatus().split(",")))
				: new ArrayList<>());
		assigneeChangeDto.setActive(assigneeChange.isActive());
		return assigneeChangeDto;
	}

	@Override
	public boolean deleteUser(long id) {
		try {
			assigneeChangeRepositoryImpl.deleteById(id);
			return true;
		} catch (DataAccessException e) {
			log.error("Database error occurred while deleting assignee change with ID {}: {}", id, e.getMessage());
			return false;
		} catch (Exception e) {
			log.error("Unexpected error occurred while deleting assignee change with ID {}: {}", id, e.getMessage());
			return false;
		}
	}

}
