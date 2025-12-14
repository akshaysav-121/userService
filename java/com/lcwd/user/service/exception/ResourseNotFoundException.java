package com.lcwd.user.service.exception;

public class ResourseNotFoundException extends RuntimeException {
	
	public ResourseNotFoundException() {
		super();
	}
	
	public ResourseNotFoundException(String messagae) {
		super(messagae);
	}

}
