package com.authentication.app.services;

import java.util.UUID;

import com.authentication.app.dto.UserDto;

public interface UserServices {
	
	//create user
	UserDto createUser(UserDto userDto);
	
	//get user by email
	UserDto getUserByEmail(String email);
	
	//update user
	UserDto updateUser(UserDto userDto , String userId);
	
	//get user by id
	UserDto getUserById(String userId);
	
	//delete user
	void  deleteUser(String userId);
	
	//get all user
	Iterable<UserDto> getAllUser();
	
	

}
