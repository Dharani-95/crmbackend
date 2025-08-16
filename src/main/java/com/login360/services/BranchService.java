package com.login360.services;

import java.util.List;

import com.login360.dto.BranchDto;
import com.login360.model.Branch;

public interface BranchService {

	Branch saveBranch(BranchDto branchDto);

	List<BranchDto> getAllBranch();

	boolean deleteBranch(Long id);
	
	Branch getByBranchCode(String branchCode);
}
