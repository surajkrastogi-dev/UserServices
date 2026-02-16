package com.example.ecommerce.user_service.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.ecommerce.user_service.Entity.UserDetails;
import com.example.ecommerce.user_service.Model.ResponseModel;
import com.example.ecommerce.user_service.Service.UserService;
import lombok.RequiredArgsConstructor;


@RequestMapping("/users")
@RestController
@RequiredArgsConstructor
public class UserController {

	private final UserService userService;
	
	@PostMapping("/create")
	public ResponseEntity<ResponseModel> createUserDetails(@RequestBody UserDetails user){
		ResponseModel response = userService.createUser(user);
		return new ResponseEntity<>(response,response.getStatus());
		
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseModel> getAllUser(){
		ResponseModel response = userService.getAllUserDetails();
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<ResponseModel> getUserById(@PathVariable("id") Long id){
		ResponseModel response = userService.getUserDetailById(id);
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	@GetMapping("/deleteById/{id}")
	public ResponseEntity<ResponseModel> deleteUserById(@PathVariable("id") Long id) {
		 ResponseModel response = userService.deleteUserById(id);
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	@PostMapping("/update")
	public ResponseEntity<ResponseModel> postMethodName(@RequestBody UserDetails user) {
		ResponseModel response = userService.updateUserDetails(user);
		return new ResponseEntity<>(response,response.getStatus());
	}
	
	
	
}
