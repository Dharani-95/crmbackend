package com.login360.services;

import java.util.List;

import com.login360.dto.DesignationDto;
import com.login360.model.Designation;

public interface DesignationService {

	Designation saveOrUpdateDesignation(DesignationDto designationDto);

	List<DesignationDto> getAllDesignation();

	List<DesignationDto> getDesignationsByDepartment(String deptCode);

	Designation getDesignation(String designCode);

}
