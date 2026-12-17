package com.authentication.app.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.authentication.app.dto.UserDto;
import com.authentication.app.services.UserServices;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
public class UserController {
	
	private final UserServices userServices;
	
	@PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){
		//return ResponseEntity.ok(userServices.createUser(userDto));
		return ResponseEntity
				.status(HttpStatus.CREATED)
				.body(userServices.createUser(userDto));
	}
	
	@GetMapping
	public ResponseEntity<Iterable<UserDto>>  getAllUser(){
		return ResponseEntity
				.ok(userServices.getAllUser());
	}
	
	@GetMapping("/email/{email}")
	public ResponseEntity<UserDto> findByEmail(@PathVariable String email) {

	    return ResponseEntity
	    		.ok(userServices.getUserByEmail(email));
	    }
	
	@DeleteMapping("/{userId}")
	public void deleteUser(@PathVariable String userId) {
		userServices.deleteUser(userId);
	}
	
	@PutMapping("/{userId}")
	public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable ("userId") String userId){
		return ResponseEntity.ok(userServices.updateUser(userDto, userId));
	}
	
	@GetMapping("/{userId}")     
	public ResponseEntity<UserDto> getUserById(@PathVariable ("userId") String userId){
		return ResponseEntity.ok(userServices.getUserById(userId));
	}
	
	
	
	

}
