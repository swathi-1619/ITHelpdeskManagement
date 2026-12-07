package com.helpdesk.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.helpdesk.dto.LoginResponseDTO;
import com.helpdesk.dto.UsersDTO;
import com.helpdesk.service.UsersService;

@RestController
@RequestMapping("/api")
public class UsersController {
	
	UsersService service;
	
	public UsersController(UsersService service) {
		this.service = service;
	}
	
	@PostMapping("/login")
	public LoginResponseDTO login(@RequestBody UsersDTO users) {
		return service.getLogin(users);
	}
}
