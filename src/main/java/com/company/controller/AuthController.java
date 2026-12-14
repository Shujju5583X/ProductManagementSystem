package com.company.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.company.dto.LoginRequest;
import com.company.dto.UserRequest;
import com.company.dto.UserResponse;
import com.company.entity.Users;
import com.company.service.UsersService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	UsersService service;

	@Autowired
	AuthenticationManager authManager;

	@PostMapping("/login")
	public UserResponse login(@Valid @RequestBody LoginRequest request) {
		try {
			authManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.username(), request.password()));
		} catch (AuthenticationException e) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password");
		}
		return new UserResponse(service.getUsersByName(request.username()));
	}

	@PostMapping("/register")
	public UserResponse register(@Valid @RequestBody UserRequest request) {
		Users us = new Users(request.getUsername(), request.getPassword(), request.getEmail(), "CUSTOMER");
		return new UserResponse(service.addUsers(us));
	}
}
