package com.ven.jsp.exception;

public class NoTeacherFoundException extends RuntimeException{
	
	private String message;
	public NoTeacherFoundException() {
		super("No Teach has found on given details");
	}
	public NoTeacherFoundException(String message) {
		this.message=message;
	}
	@Override
	public String toString() {
		return this.message;
	}

}
