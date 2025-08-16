package com.login360.util;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;


public class FrameResponseUtil {

	public static final String MESSAGE = "message";
	public static final String STATUS = "status";
	public static final String UID = "uid";
	public static final String TIMESTAMP = "timestamp";

	public static ResponseEntity<Map<String, Object>> generateResponse(String message, HttpStatus status) {
		Map<String, Object> genResponse = new HashMap<>();
		genResponse.put(MESSAGE, message);
		genResponse.put(STATUS, status);
		genResponse.put(TIMESTAMP, new Date());
		return new ResponseEntity<>(genResponse, HttpStatus.OK);
	}

	public static ResponseEntity<Map<String, Object>> generateResponse(String message, String key,Object value, HttpStatus status) {
		Map<String, Object> genResponse = new HashMap<>();
		genResponse.put(MESSAGE, message);
		genResponse.put(key, value);
		genResponse.put(STATUS, status);
		genResponse.put(TIMESTAMP, new Date());
		return new ResponseEntity<>(genResponse, HttpStatus.OK);
	}

}
