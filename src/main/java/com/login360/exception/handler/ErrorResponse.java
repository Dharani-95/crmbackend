package com.login360.exception.handler;

import java.util.Date;

import org.springframework.http.HttpStatus;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class ErrorResponse {

	private HttpStatus status;
	private String message;
	private Date timestamp;

	public ErrorResponse(Date timestamp, String message, HttpStatus status) {
		this.status = status;
		this.message = message;
		this.timestamp = timestamp;
	}
}
