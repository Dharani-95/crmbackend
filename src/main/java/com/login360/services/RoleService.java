package com.login360.services;

import java.util.List;

import com.login360.dto.RoleDto;
import com.login360.model.Role;

public interface RoleService {

	Role saveOrUpdateRole(RoleDto roleDto);

	List<RoleDto> getAllRoles();
	
	List<RoleDto> getActiveRoles();
	
	Role getRole(String roleCode);

}
