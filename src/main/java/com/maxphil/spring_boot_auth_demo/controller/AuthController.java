package com.maxphil.spring_boot_auth_demo.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maxphil.spring_boot_auth_demo.dto.UserResponseDTO;
import com.maxphil.spring_boot_auth_demo.service.AuthService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api")
public class AuthController {

	private final AuthService service;

	public AuthController(final AuthService service) {
		this.service = service;

	}

	@PostMapping("/register")
	public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody Map<String, String> user) {

		UserResponseDTO DTOUser = service.registerUser(user.get("email"), user.get("password"));

		return ResponseEntity.ok(DTOUser);
	}

	@PostMapping("/login")
	public ResponseEntity<UserResponseDTO> loginUser(@Valid @RequestBody Map<String, String> user) {
		System.out.println("check 1");
		UserResponseDTO DTOUser = service.loginUser(user.get("email"), user.get("password"));
		System.out.println("Input email: " + user.get("email"));
		System.out.println("Input password: " + user.get("password"));
		return ResponseEntity.ok(DTOUser);
	}

}
