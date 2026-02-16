package com.example.ecommerce.user_service.ServiceImpl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.example.ecommerce.user_service.Entity.UserDetails;
import com.example.ecommerce.user_service.Handler.UserNotFoundException;
import com.example.ecommerce.user_service.Model.ResponseModel;
import com.example.ecommerce.user_service.Repository.UserRepository;
import com.example.ecommerce.user_service.Service.UserService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
	
	private final UserRepository userRepository;
	
	@Override
	public ResponseModel getAllUserDetails(){
		try {
			List<UserDetails> userList = userRepository.findAll();
			return new ResponseModel("Success",HttpStatus.OK,userList);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseModel("Error "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	public ResponseModel getUserDetailById(long userId) {
		try {
			UserDetails user = userRepository.findByUserId(userId)
					.orElseThrow(()-> new UserNotFoundException(userId));
			return new ResponseModel("Success",HttpStatus.OK,user);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseModel("Error "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	public ResponseModel createUser(UserDetails user){
		try {
//			UserDetails existUser = userRepository.findByUserName(user.getUserName()).orElseThrow(()-> new UserNotFoundException(user.getUserName()) );
//			if(existUser!=null) {
//				return new ResponseModel("User Already Exist with userName!",HttpStatus.ACCEPTED);
//			}
			
			UserDetails newUser = new UserDetails();
			newUser.setUserEmail(user.getUserEmail());
			newUser.setUserName(user.getUserName());
			userRepository.save(newUser);
			return new ResponseModel("User Created Success!",HttpStatus.OK);
			
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseModel("Error "+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	@Transactional
	public ResponseModel updateUserDetails(UserDetails user) {
		try {
			UserDetails existingUser = userRepository.findByUserName(user.getUserName())
					.orElseThrow(()-> new UserNotFoundException(user.getUserName()));
			existingUser.setUserEmail(user.getUserEmail());
			existingUser.setUserName(user.getUserName());
			return new ResponseModel("Success",HttpStatus.OK,existingUser);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseModel("Error"+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@Override
	public ResponseModel deleteUserById(Long userId) {
		try {
			 
			UserDetails user = userRepository.findByUserId(userId).orElseThrow(()-> new UserNotFoundException(userId));
			 
			 if(user!=null) {
				 userRepository.deleteById(userId);
				 return new ResponseModel("Success",HttpStatus.OK);
			 }
			 return new ResponseModel("Failed Not Found User with Id "+userId,HttpStatus.ACCEPTED);
			 
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseModel("Error"+e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

}
