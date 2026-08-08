package com.ronie.ticketnest.exception;

public class InsufficientAmountException extends RuntimeException{
	public InsufficientAmountException(String msg) {
		super(msg);
	}
}
