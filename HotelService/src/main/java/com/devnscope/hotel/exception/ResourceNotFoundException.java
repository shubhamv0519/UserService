package com.devnscope.hotel.exception;

public class ResourceNotFoundException extends RuntimeException {
	
	public ResourceNotFoundException(String s) {
		super(s);
		
	}
	//if pass blank then throw this exception
	public ResourceNotFoundException() {
		super("Resource not found");
	}
	

}
