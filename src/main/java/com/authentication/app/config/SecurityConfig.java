package com.authentication.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
	

	
	


@Bean
public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http.csrf(AbstractHttpConfigurer::disable);

    http.authorizeHttpRequests(auth ->
        auth
            .requestMatchers("/api/v1/auth/register").permitAll()
            .requestMatchers("/api/v1/auth/login").permitAll()
            .anyRequest().authenticated()
    );

    http.httpBasic(Customizer.withDefaults());

    return http.build();
}


	
	@Bean
	public  PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

//    @Bean
//    public UserDetailsService users(PasswordEncoder passwordEncoder) {
//    	
//    	UserDetails user1 =  User.builder()
//    			.username("Adipurush")
//    			.password(passwordEncoder.encode("adi"))
//    			.roles("Admin")
//    			.build();
//    	
//    	return new InMemoryUserDetailsManager(user1);
//    			
//    }
}