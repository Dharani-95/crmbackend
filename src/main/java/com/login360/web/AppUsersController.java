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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.AppUsersDto;
import com.login360.dto.JwtTokenInfo;
import com.login360.dto.SignupDto;
import com.login360.model.AppUsers;
import com.login360.services.AppUserServices;
import com.login360.util.FrameResponseUtil;
import com.login360.util.JwtServiceUtil;
import com.login360.util.ResponseMessageUtil;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/appuser")
public class AppUsersController {

	private final AppUserServices appUserServices;
	private final JwtServiceUtil jwtServiceUtil;

	public AppUsersController(AppUserServices appUserServices, JwtServiceUtil jwtServiceUtil) {
		this.appUserServices = appUserServices;
		this.jwtServiceUtil = jwtServiceUtil;
	}

	@PostMapping("/save")
	public ResponseEntity<Map<String, Object>> saveAppUser(@RequestBody SignupDto signupDto) {
		log.debug("saveAppUser - Received: {}", signupDto.getEmail());
		if (signupDto == null || signupDto.getEmail().isEmpty()) {
			return FrameResponseUtil.generateResponse("Invalid input data", HttpStatus.BAD_REQUEST);
		}
		final AppUsers appUsers = appUserServices.saveAppUsers(signupDto);
		return appUsers != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get/all")
	public ResponseEntity<List<AppUsersDto>> getAllAppUsers() {
		log.info("Fetching all app users");
		final List<AppUsersDto> users = appUserServices.getAllAppUsers();
		return new ResponseEntity<>(users, HttpStatus.OK);
	}

	@GetMapping("/get/active")
	public ResponseEntity<List<AppUsersDto>> getActiveAppUsers() {
		log.info("Fetching active app users");
		final List<AppUsersDto> activeUsers = appUserServices.getActiveAppUsers();
		return new ResponseEntity<>(activeUsers, HttpStatus.OK);
	}

	@GetMapping("/get/department")
	public ResponseEntity<List<AppUsersDto>> getActiveAppUsersByDepartment(@RequestParam String deptCode) {
		log.info("Fetching active app users by department");
		final List<AppUsersDto> departmentUsers = appUserServices.getActiveAppUsersByDepartment(deptCode);
		return new ResponseEntity<>(departmentUsers, HttpStatus.OK);
	}

	@GetMapping("/get")
	public ResponseEntity<AppUsersDto> getAppUser(HttpServletRequest request) {
		log.info("Fetching app user based on JWT token");
		final JwtTokenInfo jwtTokenInfo = jwtServiceUtil.getTokenInfo(request);
		final AppUsersDto appUser = appUserServices.getAppUser(jwtTokenInfo.getUid());
		if (appUser == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(appUser, HttpStatus.OK);
	}

	@GetMapping("/get/id")
	public ResponseEntity<AppUsersDto> getAppUserByUid(@RequestParam String uid) {
		log.info("Fetching app user by UID: {}", uid);
		if (uid == null || uid.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		final AppUsersDto appUser = appUserServices.getAppUser(uid);
		if (appUser == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		return new ResponseEntity<>(appUser, HttpStatus.OK);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Map<String, Object>> deleteAppUser(@PathVariable long id) {
		log.debug("Deleting app user with ID: {}", id);
		if (id <= 0) {
			return FrameResponseUtil.generateResponse("Invalid ID", HttpStatus.BAD_REQUEST);
		}
		final boolean isDeleted = appUserServices.deleteUser(id);
		return isDeleted ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);
	}

}
