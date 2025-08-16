package com.login360.services;

import java.util.List;

import com.login360.dto.DepartmentDto;
import com.login360.model.Department;

public interface DepartmentService {

	Department saveOrUpdateDepartment(DepartmentDto departmentDto);

	List<DepartmentDto> getAllDepartments();

	Department getDepartment(String deptCode);

	List<DepartmentDto> getActiveDepartment();

}
