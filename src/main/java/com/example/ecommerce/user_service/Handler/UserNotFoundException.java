package com.example.ecommerce.user_service.Handler;

public class UserNotFoundException extends RuntimeException{
	
	public UserNotFoundException(String userName) {
		super("User not found with username :"+userName);
	}
	
	public UserNotFoundException(Long userId) {
		super("User not found with userId :"+userId);
	}

}
