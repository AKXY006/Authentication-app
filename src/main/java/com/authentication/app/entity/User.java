package com.authentication.app.entity;

import java.time.Instant;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="users")
public class User implements UserDetails{
	
	@Id
	@GeneratedValue(strategy = GenerationType.UUID) 
	
	@Column(name="user_id")
	private UUID id;
	
	@Column(unique = true)
	private String email;
	
	private String name;
	private String password;
	private String image;
	@Builder.Default
	private boolean enable = true;           //active or not
	private Instant createAt = Instant.now();
	private Instant updateAt = Instant.now();
	
	@Enumerated(EnumType.STRING)
	private Provider provider = Provider.LOCAL; 
	
	@ManyToMany(fetch =FetchType.EAGER)
	@JoinTable(name="user_roles", joinColumns = @JoinColumn(name ="user_id"),
	inverseJoinColumns = @JoinColumn(name="role_id"))
	private Set<Role> roles = new HashSet<>();
	
    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        if(createAt ==null) {
        	createAt = now;
        	updateAt = now;
        }
    }

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return roles.stream()
				.map(role -> (GrantedAuthority) () -> role.getName())
				.toList();
	}

	@Override
	public String getUsername() {
		return email;
	}
	
	@Override
	public boolean isEnabled() {
	    return enable;
	}
	
	
	 

}
