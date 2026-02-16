package com.example.ecommerce.user_service.Service;

import java.util.List;

import com.example.ecommerce.user_service.Entity.UserDetails;
import com.example.ecommerce.user_service.Model.ResponseModel;

public interface UserService {

	public ResponseModel getAllUserDetails();
	public ResponseModel getUserDetailById(long userId);
	public ResponseModel createUser(UserDetails user);
	public ResponseModel updateUserDetails(UserDetails user);
	public ResponseModel deleteUserById(Long userId);
	
}
