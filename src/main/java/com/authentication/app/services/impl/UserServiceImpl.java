package com.authentication.app.services.impl;

import java.time.Instant;
import java.util.UUID;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.authentication.app.dto.UserDto;
import com.authentication.app.entity.Provider;
import com.authentication.app.entity.User;
import com.authentication.app.exception.ResourceNotFoundException;
import com.authentication.app.helper.UserHelper;
import com.authentication.app.repository.UserRepository;
import com.authentication.app.services.UserServices;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserServices{
	
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;

	@Override
	@Transactional
	public UserDto createUser(UserDto userDto) {
		
		if(userDto.getEmail() == null || userDto.getEmail().isBlank()) {
			throw new IllegalArgumentException("Email is required");
		} 
		if(userRepository.existsByEmail(userDto.getEmail())){
			throw new IllegalArgumentException("Email already exists");
		}
		
		
		//ModelMapper is used to convert userDto to User
		User user = modelMapper.map(userDto, User.class);
		
		user.setProvider(userDto.getProvider() != null ? userDto.getProvider() : Provider.LOCAL);
		
		User saveUser = userRepository.save(user);
		
		return modelMapper.map(saveUser, UserDto.class);
	}
	
	
	@Override
	@Transactional(readOnly = true)
	public Iterable<UserDto> getAllUser() {
	
		return userRepository
				.findAll()
				.stream()
				.map(user -> modelMapper.map(user, UserDto.class))
				.toList();
				
	}

	@Override
	@Transactional(readOnly = true)
	public UserDto getUserByEmail(String email) {
		User user = userRepository
		            .findByEmail(email)
		            .orElseThrow(() -> new ResourceNotFoundException("Email not found"));
		return modelMapper.map(user, UserDto.class);
	}
	
	@Override
	@Transactional
	public void deleteUser(String userId) {
		
		UUID uId = UserHelper.parseUuid(userId);
		User user = userRepository
				.findById(uId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with given id"));
		        userRepository.delete(user);
	}
	
	@Override
	@Transactional(readOnly = true)
	public UserDto getUserById(String userId) {
		
		User user = userRepository
				.findById(UserHelper.parseUuid(userId))
				.orElseThrow(() -> new ResourceNotFoundException("User not found with given id"));
		
		return modelMapper.map(user, UserDto.class); 
		
	}

	@Override
	@Transactional
	public UserDto updateUser(UserDto userDto, String userId) {
		UUID uuid = UserHelper.parseUuid(userId);
		
		User user = userRepository
				.findById(uuid)
				.orElseThrow(() -> new ResourceNotFoundException("User not found with given id"));
		
		if(userDto.getName() != null)  user.setName(userDto.getName());
		if(userDto.getPassword() != null) user.setPassword(userDto.getPassword());
		if(userDto.getImage() != null) user.setImage(userDto.getImage());
		if(userDto.getProvider() != null) user.setProvider(userDto.getProvider());
		if (userDto.getEnable() != null) user.setEnable(userDto.getEnable());
		
		user.setUpdateAt(Instant.now());
		
		
		User updateUser = userRepository.save(user);
		
		return modelMapper.map(updateUser, UserDto.class);
	}
}
