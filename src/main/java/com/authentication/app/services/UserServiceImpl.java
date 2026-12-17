package com.authentication.app.services;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.authentication.app.dto.UserDto;
import com.authentication.app.entity.Provider;
import com.authentication.app.entity.User;
import com.authentication.app.exception.ResourceNotFoundException;
import com.authentication.app.repository.UserRepository;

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
	public UserDto updateUser(UserDto userDto, String userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserDto getUserById(String userId) {
		// TODO Auto-generated method stub
		return null;
	}


}
