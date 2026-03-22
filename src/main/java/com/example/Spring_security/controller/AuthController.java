package com.example.Spring_security.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Spring_security.dto.LoginDTO;
import com.example.Spring_security.dto.RegisterDTO;
import com.example.Spring_security.entity.Users;
import com.example.Spring_security.service.AuthService;
import com.example.Spring_security.service.JwtService;

@RestController
public class AuthController {
	@Autowired
	private AuthService authService;
	@Autowired
	private JwtService jwtService;

	@PostMapping("/register")
	public String register(@RequestBody RegisterDTO registerDto) {
		return authService.register(registerDto);
	}

	@PostMapping("/login")	
	public String login(@RequestBody LoginDTO loginDto) {
		Users user = authService.login(loginDto);
		String token = jwtService.generateToken(user);
		return token;
	}
	
	/*
	 * @PostMapping("/login") public String login(@RequestBody LoginDTO loginDto) {
	 * Users user = authService.login(loginDto); String token =
	 * jwtService.generateToken(user); return token; }
	 */

}
