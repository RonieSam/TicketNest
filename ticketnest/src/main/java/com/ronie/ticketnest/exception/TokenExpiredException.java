package com.ronie.ticketnest.exception;

public class TokenExpiredException extends RuntimeException{
	
	public TokenExpiredException(String msg) {
		super(msg);
	}
}
