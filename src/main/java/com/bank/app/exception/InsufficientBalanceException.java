package com.bank.app.exception;

public class InsufficientBalanceException extends RuntimeException 
{
	public InsufficientBalanceException(String msg) {
		super(msg);
	}

}
