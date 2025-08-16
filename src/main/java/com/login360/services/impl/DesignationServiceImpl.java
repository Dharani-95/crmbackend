package com.login360.services.impl;

import java.util.Collections;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.DepartmentRepositoryImpl;
import com.login360.dao.DesignationRepositoryImpl;
import com.login360.dto.DesignationDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Department;
import com.login360.model.Designation;
import com.login360.services.DesignationService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class DesignationServiceImpl implements DesignationService {

	private final DesignationRepositoryImpl designationRepositoryImpl;
	private final DepartmentRepositoryImpl departmentRepositoryImpl;
	private final ModelMapper modelMapper;

	public DesignationServiceImpl(DesignationRepositoryImpl designationRepositoryImpl,
			DepartmentRepositoryImpl departmentRepositoryImpl, ModelMapper modelMapper) {
		this.designationRepositoryImpl = designationRepositoryImpl;
		this.departmentRepositoryImpl = departmentRepositoryImpl;
		this.modelMapper = modelMapper;
	}

	@Override
	public Designation saveOrUpdateDesignation(DesignationDto designationDto) {
		log.info("saveOrUpdateDesignation");
		try {
			final Department department = departmentRepositoryImpl
					.findByCode(designationDto.getDeptCode().toUpperCase())
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.DEPARTMENT_NOT_FOUND));
			final Designation designation = modelMapper.map(designationDto, Designation.class);
			designation.setCode(designation.getCode().toUpperCase());
			designation.setDepartment(department);
			designation.setActive(designationDto.isActive());
			return designationRepositoryImpl.save(designation);
		} catch (RecordNotFoundException e) {
			log.error("Record Error: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error: saveOrUpdateDesignation  {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.DESIGNATION_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<DesignationDto> getAllDesignation() {
		log.info("getAllDesignation");
		try {
			return designationRepositoryImpl.findAllByOrderByIdDesc().stream().map(this::generateDesignation).toList();
		} catch (Exception e) {
			log.error("Error fetching all designations: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<DesignationDto> getDesignationsByDepartment(String deptCode) {
		log.info("getDesignationsByDepartment");
		try {
			final Department department = departmentRepositoryImpl.findByCode(deptCode)
					.orElseThrow(() -> new RecordNotFoundException(ExceptionMessageUtil.DEPARTMENT_NOT_FOUND));
			final List<Designation> listDesignation = designationRepositoryImpl.findAllByDepartmentAndActive(department,
					true);
			return listDesignation.stream().map(this::generateDesignation).toList();
		} catch (RecordNotFoundException e) {
			log.error("Error: getDesignationsByDepartment {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error fetching designations by department: {}", e.getMessage());
			return Collections.emptyList();
		}
	}

	private DesignationDto generateDesignation(Designation design) {
		final DesignationDto designationDto = modelMapper.map(design, DesignationDto.class);
		designationDto.setDeptName(design.getDepartment().getName());
		designationDto.setDeptCode(design.getDepartment().getCode());
		return designationDto;
	}

	@Override
	@Transactional(readOnly = true)
	public Designation getDesignation(String designCode) {
		log.info("getDesignation");
		log.debug("Designation code: {}", designCode);
		try {
			final Designation designation = designationRepositoryImpl.findByCode(designCode);
			if (designation == null) {
				throw new RecordNotFoundException(ExceptionMessageUtil.DESIGNATION_NOT_FOUND);
			}
			return designation;
		} catch (RecordNotFoundException e) {
			log.error("Error: {}", e.getMessage());
			throw e;
		} catch (Exception e) {
			log.error("Error: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}
}
