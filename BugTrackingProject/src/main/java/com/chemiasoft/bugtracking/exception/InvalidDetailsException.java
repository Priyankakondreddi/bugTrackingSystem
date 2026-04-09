package com.chemiasoft.bugtracking.exception;

public class InvalidDetailsException extends RuntimeException{

	
	private static final long serialVersionUID = 1L;
	public InvalidDetailsException(String message) {
		super(message);
	}
	public InvalidDetailsException() {
		super();
	}

}
