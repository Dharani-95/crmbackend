package com.login360.services.impl;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.AppUsersRepositoryImpl;
import com.login360.dto.AppUsersDto;
import com.login360.dto.SignupDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.AppUsers;
import com.login360.model.Department;
import com.login360.services.AppUserServices;
import com.login360.services.DepartmentService;
import com.login360.services.DesignationService;
import com.login360.services.RoleService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Slf4j
@Service
public class AppUserServiceImpl implements AppUserServices {

	public static final String SINGLE = "SIN";
	public static final String MULTI = "MUL";

	private final AppUsersRepositoryImpl appUsersRepositoryImpl;
	private final BCryptPasswordEncoder passwordEncoder;
	private final RoleService roleService;
	private final DepartmentService departmentService;
	private final DesignationService designationService;

	public AppUserServiceImpl(AppUsersRepositoryImpl appUsersRepositoryImpl, BCryptPasswordEncoder passwordEncoder,
			RoleService roleService, DepartmentService departmentService, DesignationService designationService) {
		this.appUsersRepositoryImpl = appUsersRepositoryImpl;
		this.passwordEncoder = passwordEncoder;
		this.roleService = roleService;
		this.departmentService = departmentService;
		this.designationService = designationService;
	}

	@Override
//	@CacheEvict(value = "appUsersCache", allEntries = true)
	@Transactional
	public AppUsers saveAppUsers(SignupDto signupDto) {
		log.info("Attempting to save user with username: {}", signupDto.getUserName());
		try {
			AppUsers appUser = new AppUsers();
			if (signupDto.getId() == 0) {
				log.info("Creating new user with username: {}", signupDto.getUserName());
				appUser.setPassword(passwordEncoder.encode(signupDto.getPassword()));
				appUser.setUid(UUID.randomUUID().toString());
			} else {
				log.info("Updating existing user with ID: {}", signupDto.getId());
				appUser = appUsersRepositoryImpl.findByid(signupDto.getId());
				if (appUser == null) {
					log.error("User with ID {} not found", signupDto.getId());
					throw new CustomRuntimeException(ExceptionMessageUtil.USER_NOT_FOUND);
				}
			}
			appUser.setActive(signupDto.isActive());
			appUser.setGender(signupDto.getGender());
			appUser.setMobileNumber(signupDto.getMobileNumber());
			appUser.setUserName(signupDto.getUserName());
			appUser.setProfile(signupDto.getProfile());
			appUser.setJoiningDate(signupDto.getJoiningDate());
			appUser.setEmail(signupDto.getEmail());
			appUser.setReportingId(signupDto.getReportingId());
			appUser.setRole(roleService.getRole(signupDto.getRoleCode()));
			if (appUser.getRole() == null) {
				log.error("Role with code {} not found", signupDto.getRoleCode());
				throw new CustomRuntimeException(ExceptionMessageUtil.ROLE_NOT_FOUND);
			}
			appUser.setDepartment(departmentService.getDepartment(signupDto.getDeptCode()));
			if (appUser.getDepartment() == null) {
				log.error("Department with code {} not found", signupDto.getDeptCode());
				throw new CustomRuntimeException(ExceptionMessageUtil.DEPARTMENT_NOT_FOUND);
			}
			appUser.setDesignation(designationService.getDesignation(signupDto.getDesignCode()));
			if (appUser.getDesignation() == null) {
				log.error("Designation with code {} not found", signupDto.getDesignCode());
				throw new CustomRuntimeException(ExceptionMessageUtil.DESIGNATION_NOT_FOUND);
			}
			appUser.setColor(signupDto.getColor());
			final AppUsers savedUser = appUsersRepositoryImpl.save(appUser);
			log.info("User saved successfully with ID: {}", savedUser.getId());
			return savedUser;
		} catch (DataAccessException e) {
			log.error("Database error occurred while saving user: {}", e.getMessage(), e);
			throw new CustomRuntimeException(ExceptionMessageUtil.APP_USER_SAVE_FAILED);
		} catch (Exception e) {
			log.error("Unexpected error occurred while saving user: {}", e.getMessage(), e);
			throw new CustomRuntimeException(ExceptionMessageUtil.APP_USER_SAVE_FAILED);
		}
	}

	@Override
//	@Cacheable(value = "appUsersCache", key = "'allUsers'")
	@Transactional(readOnly = true)
	public List<AppUsersDto> getAllAppUsers() {
		log.info("Fetching all app users");
		try {
			final List<AppUsers> allUsers = appUsersRepositoryImpl.findAllByOrderByIdDesc();
			if (allUsers.isEmpty()) {
				log.info("No users found.");
			} else {
				log.info("Fetched {} app users.", allUsers.size());
			}
			return allUsers.stream().map(user -> frameUser(user, MULTI)).toList();
		} catch (DataAccessException e) {
			log.error("Database error occurred while fetching all users: {}", e.getMessage(), e);
			return  Collections.emptyList();

		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching all users: {}", e.getMessage(), e);
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
//	@Cacheable(value = "appUsersCache", key = "'allUsers_active'")
	public List<AppUsersDto> getActiveAppUsers() {
		log.info("Fetching active users");
		try {
			final List<AppUsers> activeUsers = appUsersRepositoryImpl.findByactive(true);
			if (activeUsers.isEmpty()) {
				log.info("No active users found.");
			} else {
				log.info("Fetched {} active users.", activeUsers.size());
			}
			return activeUsers.stream().map(user -> frameUser(user, MULTI)).toList();
		} catch (DataAccessException e) {
			log.error("Database error occurred while fetching active users: {}", e.getMessage(), e);
			return Collections.emptyList();
		} catch (Exception e) {
			log.error("Unexpected error occurred while fetching active users: {}", e.getMessage(), e);
			return Collections.emptyList();
		}
	}

	@Override
	//@Transactional(readOnly = true)
	public List<AppUsersDto> getActiveAppUsersByDepartment(String deptCode) {
		log.info("Fetching active users for department code: {}", deptCode);
		try {
			final Department department = departmentService.getDepartment(deptCode);
			if (department == null) {
				log.warn("Department not found for code: {}", deptCode);
				return Collections.emptyList();
			}
			final List<AppUsers> activeUsers = appUsersRepositoryImpl.findByactiveAndDepartment(true, department);
			if (activeUsers.isEmpty()) {
				log.info("No active users found for department: {}", deptCode);
			}
			return activeUsers.stream().map(user -> frameUser(user, MULTI)).toList();

		} catch (Exception e) {
			log.error("Error fetching active users for department: {}", deptCode, e);
			return Collections.emptyList();
		}
	}

	@Override
	public AppUsersDto frameUser(AppUsers appUser, String type) {
		final AppUsersDto appUsersDto = new AppUsersDto();
		appUsersDto.setActive(appUser.isActive());
		appUsersDto.setDeptCode(appUser.getDepartment() != null ? appUser.getDepartment().getCode() : null);
		appUsersDto.setDeptName(appUser.getDepartment() != null ? appUser.getDepartment().getName() : null);
		appUsersDto.setDesignCode(appUser.getDesignation() != null ? appUser.getDesignation().getCode() : null);
		appUsersDto.setDesignName(appUser.getDesignation() != null ? appUser.getDesignation().getName() : null);
		appUsersDto.setRoleCode(appUser.getRole() != null ? appUser.getRole().getCode() : null);
		appUsersDto.setRoleName(appUser.getRole() != null ? appUser.getRole().getName() : null);
		appUsersDto.setUserName(appUser.getUsername());
		appUsersDto.setEmail(appUser.getEmail());
		appUsersDto.setGender(appUser.getGender());
		appUsersDto.setJoiningDate(appUser.getJoiningDate());
		appUsersDto.setMobileNumber(appUser.getMobileNumber());
		appUsersDto.setId(appUser.getId());
		appUsersDto.setUid(appUser.getUid());
		if (appUser.getReportingId() != null) {
			final AppUsers reporting = getAppUserById(appUser.getReportingId());
			if (reporting != null) {
				appUsersDto.setReportingId(reporting.getUid());
				appUsersDto.setReportingName(reporting.getUsername());
			} else {
				log.warn("Reporting user with ID {} not found.", appUser.getReportingId());
				appUsersDto.setReportingId(null);
				appUsersDto.setReportingName(null);
			}
		} else {
			appUsersDto.setReportingId(null);
			appUsersDto.setReportingName(null);
		}
		if ("SINGLE".equals(type)) {
			appUsersDto.setProfile(appUser.getProfile());
		} else {
			appUsersDto.setProfile(null);
		}
		appUsersDto.setColor(appUser.getColor());
		return appUsersDto;
	}

	@Override
//	@CacheEvict(value = "appUsersCache", allEntries = true)
	@Transactional
	public boolean deleteUser(long id) {
		try {
			if (!appUsersRepositoryImpl.existsById(id)) {
				log.info("User with ID {} not found. Deletion skipped.", id);
				return false;
			}
			appUsersRepositoryImpl.deleteById(id);
			log.info("User with ID {} successfully deleted.", id);
			return true;

		} catch (DataAccessException e) {
			log.error("Database error occurred while deleting user with ID {}: {}", id, e.getMessage());
			return false;

		} catch (Exception e) {
			log.error("Unexpected error occurred while deleting user with ID {}: {}", id, e.getMessage());
			return false;
		}
	}

	@Override
	@Transactional(readOnly = true)
	public AppUsersDto getAppUser(String uid) {
		if (uid == null || uid.isEmpty()) {
			log.warn("Invalid user ID provided: {}", uid);
			throw new CustomRuntimeException(ExceptionMessageUtil.INVALID_USER_ID);
		}
		try {
			final AppUsers appUsers = appUsersRepositoryImpl.findByuid(uid);
			if (appUsers == null) {
				log.info("User not found for UID AppUsers: {}", uid);
				throw new CustomRuntimeException(ExceptionMessageUtil.USER_NOT_FOUND);
			}
			return frameUser(appUsers, SINGLE);
		} catch (CustomRuntimeException e) {
			log.warn("Handled error for UID: {} - {}", uid, e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Unexpected error processing user lookup for UID: {}", uid, e);
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public AppUsers getAppUserById(String uid) {
		if (uid == null || uid.isEmpty()) {
			log.warn("Invalid user ID provided: {}", uid);
			throw new CustomRuntimeException(ExceptionMessageUtil.INVALID_USER_ID);
		}
		try {
			final AppUsers appUsers = appUsersRepositoryImpl.findByuid(uid);
			if (appUsers == null) {
				log.info("User not found for UID: {}", uid);
				throw new CustomRuntimeException(ExceptionMessageUtil.USER_NOT_FOUND);
			}
			return appUsers;
		} catch (RecordNotFoundException e) {
			log.warn("User not found for UID: {}", uid);
			throw new CustomRuntimeException(e.getMessage());
		} catch (Exception e) {
			log.error("Error processing user lookup for UID: {}", uid, e);
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	

}
