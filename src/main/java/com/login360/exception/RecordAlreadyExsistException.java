package com.login360.exception;

public class RecordAlreadyExsistException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public RecordAlreadyExsistException(String message) {
		super(message);
	}

}
