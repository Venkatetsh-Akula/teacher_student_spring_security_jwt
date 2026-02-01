package com.ven.jsp.exception;

public class NoStudentFoundException extends RuntimeException{
	private String message;
	public NoStudentFoundException() {
		super("No Student Found On Given Details");
	}
	public NoStudentFoundException(String message) {
		this.message=message;
	}
	@Override
	public String toString() {
		return this.message;
	}
}
