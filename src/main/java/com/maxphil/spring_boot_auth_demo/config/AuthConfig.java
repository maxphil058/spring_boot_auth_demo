package com.maxphil.spring_boot_auth_demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AuthConfig {

	@Bean
	public PasswordEncoder encoder() {

		return new BCryptPasswordEncoder();
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable()) // disable CSRF protection
				.authorizeHttpRequests(auth -> auth.requestMatchers("/api/register", "/api/login").permitAll() // allow
																												// these
						.anyRequest().authenticated() // everything else is protected
				).headers(headers -> headers.frameOptions(frame -> frame.disable())); // for H2 DB access

		return http.build();
	}

}
