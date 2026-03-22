package com.example.Spring_security.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Spring_security.entity.Users;
import com.example.Spring_security.service.UsersService;

@RestController
public class UserController {
	@Autowired
	private UsersService service;

	@GetMapping("/user")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	public String user() {
		return "Hello! You are logged in!";
	}

	@GetMapping("/users/all")
	@PreAuthorize("hasRole('ADMIN')")
	public List<Users> getAllUsers() {
		return service.getAllUsers();
	}

}
