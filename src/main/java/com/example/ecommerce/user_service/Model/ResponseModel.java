package com.example.ecommerce.user_service.Model;

import java.util.List;
import org.springframework.http.HttpStatus;

import com.example.ecommerce.user_service.Entity.UserDetails;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
@Getter @Setter @ToString
public class ResponseModel {

	private String message;
	private HttpStatus status;
	private List<?> data;
	private UserDetails user;
	
	public ResponseModel(String message,HttpStatus status) {
		this.message = message;
		this.status = status;
	}
	
	public ResponseModel(String message,HttpStatus status,List<?> list) {
		this.message = message;
		this.status = status;
		this.data=list;
	}
	
	public ResponseModel(String message,HttpStatus status,UserDetails user) {
		this.message = message;
		this.status = status;
		this.user=user;
	}
}
