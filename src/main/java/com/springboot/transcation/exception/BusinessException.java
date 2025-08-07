package com.springboot.transcation.exception;

public class BusinessException extends RuntimeException {

	private static final long serialVersionUID = -1653570180275039166L;
	private String message;
	public BusinessException() {
		
	}
	public BusinessException(String message) {
		super();
		this.message = message;
	}
	
	
	
}
