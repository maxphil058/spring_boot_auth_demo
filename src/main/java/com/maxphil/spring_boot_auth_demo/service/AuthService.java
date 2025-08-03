package com.maxphil.spring_boot_auth_demo.service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.maxphil.spring_boot_auth_demo.dto.UserResponseDTO;
import com.maxphil.spring_boot_auth_demo.model.User;
import com.maxphil.spring_boot_auth_demo.repository.AuthRepository;

@Service
public class AuthService {

	private final AuthRepository authRepo;

	private PasswordEncoder encoder;

	public AuthService(final AuthRepository authRepo, final PasswordEncoder encoder) {

		this.authRepo = authRepo;
		this.encoder = encoder;
	}

	public UserResponseDTO registerUser(String email, String password) {

		if (authRepo.findByEmail(email).isPresent()) {
			throw new RuntimeException("User found");
		}

		User userToSave = new User(email, encoder.encode(password));

		User potentialUser = authRepo.save(userToSave);

		return new UserResponseDTO(potentialUser.getId(), potentialUser.getEmail());

	}

	public UserResponseDTO loginUser(String email, String password) {

		System.out.println("check 2");
		System.out.println(email);

		Optional<User> optionalUser = authRepo.findByEmail(email);
		if (optionalUser.isEmpty()) {
			throw new RuntimeException("Email is invalid!");
		}
		System.out.println("check 3");
		User potentialUser = optionalUser.get();

		System.out.println("check 4");
		if (!encoder.matches(password, potentialUser.getPassword())) {
			throw new RuntimeException("Password is invalid!");
		}
		System.out.println("check 5");
		return new UserResponseDTO(potentialUser.getId(), potentialUser.getEmail());

	}

//	end 
}
