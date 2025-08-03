package com.maxphil.spring_boot_auth_demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.maxphil.spring_boot_auth_demo.model.User;

public interface AuthRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);
}
