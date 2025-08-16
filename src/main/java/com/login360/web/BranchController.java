package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.BranchDto;
import com.login360.model.Branch;
import com.login360.services.BranchService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/branch")
public class BranchController {

	private final BranchService branchService;

	public BranchController(BranchService branchService) {
		this.branchService = branchService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveBranch(@RequestBody BranchDto branchDto,
			HttpServletRequest request) {
		log.debug("saveBranch - Received branchDto: {}", branchDto.getBranchName());
		if (branchDto == null || branchDto.getBranchName() == null || branchDto.getBranchName().isEmpty()) {
			return FrameResponseUtil.generateResponse("Branch name is required", HttpStatus.BAD_REQUEST);
		}
		final Branch branch = branchService.saveBranch(branchDto);
		return branch != null
				? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, "branch", branch, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<BranchDto>> getAllBranches() {
		log.info("Fetching all branches");
		final List<BranchDto> branches = branchService.getAllBranch();
		return new ResponseEntity<>(branches, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteBranch(@PathVariable Long id, HttpServletRequest request) {
		log.debug("deleteBranch - ID: {}", id);
		if (id == null || id <= 0) {
			return FrameResponseUtil.generateResponse("Invalid branch ID", HttpStatus.BAD_REQUEST);
		}
		final boolean isDeleted = branchService.deleteBranch(id);
		return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.DELETED, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}
}
