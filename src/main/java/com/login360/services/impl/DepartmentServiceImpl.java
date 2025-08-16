package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.DepartmentRepositoryImpl;
import com.login360.dto.DepartmentDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Department;
import com.login360.services.DepartmentService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DepartmentServiceImpl implements DepartmentService {

	private final DepartmentRepositoryImpl departmentRepositoryImpl;
	private final ModelMapper modelMapper;

	public DepartmentServiceImpl(DepartmentRepositoryImpl departmentRepositoryImpl, ModelMapper modelMapper) {
		this.departmentRepositoryImpl = departmentRepositoryImpl;
		this.modelMapper = modelMapper;
	}

	@Override
	public Department saveOrUpdateDepartment(DepartmentDto departmentDto) {
		log.info("saveOrUpdateDepartment");
		try {
			final Department department = modelMapper.map(departmentDto, Department.class);
			department.setCode(department.getCode().toUpperCase());
			return departmentRepositoryImpl.save(department);
		} catch (Exception e) {
			log.error("Error saving/updating department: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DEPARTMENT_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<DepartmentDto> getAllDepartments() {
		log.info("getAllDepartments");
		try {
			final List<Department> departments = departmentRepositoryImpl.findAllByOrderByIdDesc();
			return departments.stream().map(dept -> modelMapper.map(dept, DepartmentDto.class)).toList();
		} catch (Exception e) {
			log.error("Error fetching all departments: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Department getDepartment(String deptCode) {
		log.info("getDepartment");
		log.debug("Department code: {}", deptCode);
		try {
			return departmentRepositoryImpl.findByCode(deptCode)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.DEPARTMENT_NOT_FOUND));
		} catch (Exception e) {
			log.error("Error fetching department: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<DepartmentDto> getActiveDepartment() {
		log.info("getActiveDepartment");
		try {
			final List<Department> activeDepartments = departmentRepositoryImpl.findAllByActive(true);
			return activeDepartments.stream().map(dept -> modelMapper.map(dept, DepartmentDto.class)).toList();
		} catch (Exception e) {
			log.error("Error fetching active departments: {}", e.getMessage());
			return Collections.emptyList();
		}
	}
}
