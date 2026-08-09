package com.ronie.ticketnest.exception;

public class EmailNotVerifiedException extends RuntimeException {
	public EmailNotVerifiedException(String msg){
		super(msg);
	}
}
