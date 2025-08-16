package com.login360.web;

import java.util.Map;

import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login360.dto.SigninDto;
import com.login360.dto.SignupDto;
import com.login360.model.AppUsers;
import com.login360.services.AppUserServices;
import com.login360.services.SigninService;
import com.login360.util.FrameResponseUtil;
import com.login360.util.ResponseMessageUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/services/auth")
public class AuthController {
	public static final String INFO = "info";

	@Autowired
	private SigninService signinService;

	@Autowired
	private AppUserServices appUserServices;

	@PostMapping("/signup")
	public ResponseEntity<Map<String, Object>> saveAppUser(@RequestBody SignupDto signupDto) {
		log.debug("saveAppUser {}", signupDto.toString());
		final AppUsers appUsers = appUserServices.saveAppUsers(signupDto);
		return appUsers != null ? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);

	}

	@PostMapping("/signin")
	public ResponseEntity<Map<String, Object>> signinUser(@RequestBody SigninDto signinDto) {
		log.debug("signinUser {}", signinDto.toString());
		Map<String, Object> token = null;
		try {
			token = signinService.signinUser(signinDto);
		} catch (AuthenticationException e) {
			e.printStackTrace();
		}
		return token != null && !token.isEmpty()
				? FrameResponseUtil.generateResponse(ResponseMessageUtil.SUCCESS, INFO, token, HttpStatus.OK)
				: FrameResponseUtil.generateResponse(ResponseMessageUtil.FAILED, HttpStatus.BAD_REQUEST);

	}

}
