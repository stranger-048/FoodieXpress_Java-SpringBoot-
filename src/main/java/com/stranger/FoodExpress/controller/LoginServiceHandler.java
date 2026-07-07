package com.stranger.FoodExpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stranger.FoodExpress.exception.LoginException;
import com.stranger.FoodExpress.model.LoginDto;
import com.stranger.FoodExpress.service.LoginService;

import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class LoginServiceHandler {
	
	@Autowired
	private LoginService loginSer;
	
	
	@PostMapping("/login")
	public ResponseEntity<String> loginAdminHandler(@RequestBody LoginDto dto) throws LoginException{
		
		String result = loginSer.loginAccount(dto);
		
		return new ResponseEntity<String>(result,HttpStatus.OK);
		
	}
	
	@PostMapping("/logout")
	public String logoutAdminHandler(@RequestParam(required = false) String key) throws LoginException {
		
		return loginSer.LogOutFromAccount(key);
		
	}
	
	

}
