package com.authentication.app.services.impl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.authentication.app.dto.UserDto;
import com.authentication.app.services.AuthService;
import com.authentication.app.services.UserServices;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService{
	
	private final UserServices userServices;

	@Override
	@Transactional
	public UserDto registerUser(UserDto userDto) {
		
		//verify email
		//verify password
        //role decide
	    UserDto userDto1 = userServices.createUser(userDto);
	    
	    return userDto1;
		
		
		
	}

}
