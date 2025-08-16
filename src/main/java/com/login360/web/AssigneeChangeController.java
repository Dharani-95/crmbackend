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

import com.login360.dto.AssigneeChangeDto;
import com.login360.model.AssigneeChange;
import com.login360.services.AssigneeChangeService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/assignee/change")
public class AssigneeChangeController {

	private final AssigneeChangeService assigneeChangeService;

	public AssigneeChangeController(AssigneeChangeService assigneeChangeService) {
		this.assigneeChangeService = assigneeChangeService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveAssigneeChange(@RequestBody AssigneeChangeDto assigneeChangeDto) {
		log.debug("saveAssigneeChange - Received DTO: AssigneeTo = {}, AssigneeFrom = {}",
				assigneeChangeDto.getAssigneeTo(), assigneeChangeDto.getAssigneeFrom());
		if (assigneeChangeDto == null || assigneeChangeDto.getAssigneeTo() == null
				|| assigneeChangeDto.getAssigneeFrom() == null) {
			return FrameResponseUtil.generateResponse("Assignee information is missing", HttpStatus.BAD_REQUEST);
		}
		final AssigneeChange assigneeChange = assigneeChangeService.saveOrUpdateAssigneeChange(assigneeChangeDto);
		return assigneeChange != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<AssigneeChangeDto>> getAllAssigneeChanges() {
		log.info("Fetching all assignee changes");
		final List<AssigneeChangeDto> assigneeChanges = assigneeChangeService.getAllAssigneeChange();
		return new ResponseEntity<>(assigneeChanges, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteAssigneeChange(@PathVariable long id) {
		log.debug("deleteAssigneeChange - ID: {}", id);
		if (id <= 0) {
			return FrameResponseUtil.generateResponse("Invalid ID provided", HttpStatus.BAD_REQUEST);
		}
		final boolean isDeleted = assigneeChangeService.deleteUser(id);
		return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

}
