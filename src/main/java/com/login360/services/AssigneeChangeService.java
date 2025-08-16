package com.login360.services;

import java.util.List;

import com.login360.dto.AssigneeChangeDto;
import com.login360.model.AssigneeChange;

public interface AssigneeChangeService  {
	
	AssigneeChange saveOrUpdateAssigneeChange(AssigneeChangeDto assigneeChangeDto);
	
	List<AssigneeChangeDto> getAllAssigneeChange();

	AssigneeChangeDto generateAssigneeChange(AssigneeChange assigneeChange);
	
	boolean deleteUser(long id);
}
