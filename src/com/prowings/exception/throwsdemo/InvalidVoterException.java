package com.prowings.exception.throwsdemo;

public class InvalidVoterException extends Exception{

	public InvalidVoterException() {
		super();
	}

	public InvalidVoterException(Throwable t) {
		super(t);
	}


	public InvalidVoterException(String message) {
		super(message);
	}

	
	
}
