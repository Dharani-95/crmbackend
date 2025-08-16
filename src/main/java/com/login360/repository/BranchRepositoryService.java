package com.login360.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.login360.model.Branch;

@Repository
public interface BranchRepositoryService extends JpaRepository<Branch, Long>{
	
	Branch findByBranchCode(String branchCode);
	
}
