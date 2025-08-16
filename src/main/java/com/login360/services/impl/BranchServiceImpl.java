package com.login360.services.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; 

import com.login360.dao.BranchRepositoryImpl;
import com.login360.dto.BranchDto;
import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordNotFoundException;
import com.login360.model.Branch;
import com.login360.services.BranchService;
import com.login360.util.ExceptionMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class BranchServiceImpl implements BranchService {
	private final BranchRepositoryImpl branchRepositoryImpl;

	public BranchServiceImpl(BranchRepositoryImpl branchRepositoryImpl) {
		this.branchRepositoryImpl = branchRepositoryImpl;
	}

	@Override
	public Branch saveBranch(BranchDto branchDto) {
		log.info("Saving branch: {}", branchDto.getBranchName());
		try {
			final Branch branch = new Branch();
			branch.setId(branchDto.getId());
			branch.setBranchName(branchDto.getBranchName());
			branch.setBranchCode(branchDto.getBranchCode().toUpperCase());
			branch.setBranchAddress(branchDto.getBranchAddress());
			branch.setBranchDescription(branchDto.getBranchdescription());
			return branchRepositoryImpl.save(branch);
		} catch (Exception e) {
			log.error("Error saving branch: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.BRANCH_SAVE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public List<BranchDto> getAllBranch() {
		log.info("Fetching all branches");
		try {
			return branchRepositoryImpl.findAll().stream().map(this::generateBranch).toList();
		} catch (Exception e) {
			log.error("Error fetching branches: {}", e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_FETCH_BRANCHES);
		}
	}

	private BranchDto generateBranch(Branch branch) {
		final BranchDto branchDto = new BranchDto();
		branchDto.setId(branch.getId());
		branchDto.setBranchName(branch.getBranchName());
		branchDto.setBranchCode(branch.getBranchCode());
		branchDto.setBranchAddress(branch.getBranchAddress());
		branchDto.setBranchdescription(branch.getBranchDescription());
		return branchDto;
	}

	@Override
	public boolean deleteBranch(Long id) {
		log.info("Deleting branch with ID: {}", id);
		try {
			final Optional<Branch> branch = branchRepositoryImpl.findById(id);
			if (branch.isPresent()) {
				branchRepositoryImpl.deleteById(id);
				return true;
			} else {
				log.warn("Branch with ID {} not found", id);
				return false;
			}
		} catch (Exception e) {
			log.error("Error deleting branch with ID {}: {}", id, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.BRANCH_DELETE_FAILED);
		}
	}

	@Override
	@Transactional(readOnly = true)
	public Branch getByBranchCode(String branchCode) {
		log.info("Fetching branch by code: {}", branchCode);
		try {
			return Optional.ofNullable(branchRepositoryImpl.findByBranchCode(branchCode))
					.orElseThrow(() -> new RecordNotFoundException("Branch with code " + branchCode + " not found"));
		} catch (RecordNotFoundException e) {
			log.error("Branch not found by code {}: {}", branchCode, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.BRANCH_NOT_FOUND);
		} catch (Exception e) {
			log.error("Error fetching branch by code {}: {}", branchCode, e.getMessage());
			throw new CustomRuntimeException(ExceptionMessageUtil.UNABLE_TO_PROCESS);
		}
	}
}
