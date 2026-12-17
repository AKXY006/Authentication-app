package com.authentication.app.dto;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.authentication.app.entity.Provider;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
    private UUID id;
	private String email;
	private String name;
	private String password;
	private String image;
	private Boolean enable = true;
	private Instant createAt = Instant.now();
	private Instant updateAt = Instant.now();
	private Provider provider = Provider.LOCAL; 
	private Set<RoleDto> roles = new HashSet<>();

}
