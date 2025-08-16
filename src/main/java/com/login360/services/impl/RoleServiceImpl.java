package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.RoleRepositoryImpl;
import com.login360.dto.RoleDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Role;
import com.login360.services.RoleService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class RoleServiceImpl implements RoleService {

	private final RoleRepositoryImpl roleRepositoryImpl;

	private final ModelMapper modelMapper;

	RoleServiceImpl(RoleRepositoryImpl roleRepositoryImpl, ModelMapper modelMapper) {
		this.roleRepositoryImpl = roleRepositoryImpl;
		this.modelMapper = modelMapper;
	}

	@Override
	public Role saveOrUpdateRole(RoleDto roleDto) {
		log.info("saveOrUpdateRole with code {}", roleDto.getCode());
		try {
			final Role role = modelMapper.map(roleDto, Role.class);
			role.setCode(role.getCode().toUpperCase());
			return roleRepositoryImpl.save(role);
		} catch (DataAccessException e) {
			log.error("Database error while saving/updating role: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.ROLE_SAVE_FAILED);
		} catch (Exception e) {
			log.error("Unexpected error while saving/updating role: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.ROLE_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<RoleDto> getAllRoles() {
		log.info("Fetching all roles");
		try {
			return roleRepositoryImpl.findAllByOrderByIdDesc().stream().map(this::convertToDto).toList();
		} catch (Exception e) {
			log.error("Error fetching all roles: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Role getRole(String roleCode) {
		log.info("Fetching role with code {}", roleCode);
		try {
			final Role role = roleRepositoryImpl.findBycode(roleCode);
			if (role == null) {
				log.warn("Role with code {} not found", roleCode);
				throw new RecordNotFoundException(ExceptionMessageUtil.ROLE_NOT_FOUND);
			}
			return role;
		} catch (RecordNotFoundException e) {
			log.error("Role not found: {}", e.getMessage());
			throw new CustomRuntimeException(e.getMessage());
		} catch (Exception e) {
			log.error("Error fetching role with code {}: {}", roleCode, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<RoleDto> getActiveRoles() {
		log.info("Fetching active roles");
		try {
			return roleRepositoryImpl.findAllByActive(true).stream().map(this::convertToDto).toList();
		} catch (Exception e) {
			log.error("Error fetching active roles: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private RoleDto convertToDto(Role role) {
		return modelMapper.map(role, RoleDto.class);
	}
}
