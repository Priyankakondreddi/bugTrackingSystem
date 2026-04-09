package com.chemiasoft.bugtracking.exception;

public class BadResponseException extends RuntimeException{

	private static final long serialVersionUID = 1L;

	public BadResponseException(String messsage) {
		super(messsage);
	}
	
	public BadResponseException() {
		super();
	}
	

}
