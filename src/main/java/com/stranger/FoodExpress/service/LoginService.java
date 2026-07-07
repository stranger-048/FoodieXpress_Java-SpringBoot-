package com.stranger.FoodExpress.service;

import com.stranger.FoodExpress.exception.LoginException;
import com.stranger.FoodExpress.model.LoginDto;

public interface LoginService {
	
	public String loginAccount(LoginDto dto) throws LoginException;
	
	public String LogOutFromAccount(String key) throws LoginException;

}
