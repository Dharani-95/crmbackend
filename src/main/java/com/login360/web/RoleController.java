package com.login360.web;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.RoleDto;
import com.login360.model.Role;
import com.login360.services.RoleService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/role")
public class RoleController {

	private final RoleService roleService;

	public RoleController(RoleService roleService) {
		this.roleService = roleService;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveRole(@RequestBody RoleDto roleDto) {
		log.debug("saveRole {}", roleDto);
		try {
			final Role role = roleService.saveOrUpdateRole(roleDto);
			if (role != null) {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK);
			} else {
				return FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
			}
		} catch (Exception e) {
			log.error("Error saving role: {}", e.getMessage(), e);
			return FrameResponseUtil.generateResponse(ResponseMessageUtil.INTERNAL_SERVER_ERROR,
					HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<RoleDto>> getAllRoles() {
		log.info("Fetching all roles");
		try {
			final List<RoleDto> roles = roleService.getAllRoles();
			return new ResponseEntity<>(roles, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching all roles: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<RoleDto>> getActiveRoles() {
		log.info("Fetching active roles");
		try {
			final List<RoleDto> activeRoles = roleService.getActiveRoles();
			return new ResponseEntity<>(activeRoles, HttpStatus.OK);
		} catch (Exception e) {
			log.error("Error fetching active roles: {}", e.getMessage(), e);
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
