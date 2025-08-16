package com.login360.exception.handler;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.login360.exception.CustomRuntimeException;
import com.login360.exception.RecordAlreadyExsistException;
import com.login360.exception.RecordNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomRuntimeException.class)
	public ResponseEntity<ErrorResponse> handleCustomRuntimeException(CustomRuntimeException ex) {
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(HttpStatus.OK).body(errorResponse);
	}

	@ExceptionHandler(RecordNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleRecordNotFoundException(RecordNotFoundException ex) {
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), HttpStatus.NOT_FOUND);
		return ResponseEntity.status(HttpStatus.OK).body(errorResponse);
	}

	@ExceptionHandler(RecordAlreadyExsistException.class)
	public ResponseEntity<ErrorResponse> handleRecordAlreadyExsistException(RecordAlreadyExsistException ex) {
		ErrorResponse errorResponse = new ErrorResponse(new Date(), ex.getMessage(), HttpStatus.CONFLICT);
		return ResponseEntity.status(HttpStatus.OK).body(errorResponse);
	}

}
