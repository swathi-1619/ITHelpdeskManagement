package com.helpdesk.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.helpdesk.dto.LoginResponseDTO;
import com.helpdesk.dto.UsersDTO;
import com.helpdesk.entity.Users;
import com.helpdesk.jwt.JwtUtil;
import com.helpdesk.repository.UsersRepository;

@Service
public class UsersService {
	private final UsersRepository usersRepo;
	private final JwtUtil jwtUtil;

	public UsersService(UsersRepository usersRepo, JwtUtil jwtUtil) {
	    this.usersRepo = usersRepo;
	    this.jwtUtil = jwtUtil;
	}
	

public LoginResponseDTO getLogin(UsersDTO usersdto) {

    // Step 1: Find user by username
    Users users = usersRepo.findByUsername(usersdto.getUsername());

    if (users == null) {
    	throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Password");
    }

    // Step 2: Check password
    if (!users.getPassword().equals(usersdto.getPassword())) {
    	throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Password");
    }

    // Step 3: Get role from database
    String role = users.getRole().name();

    // Step 4: Generate JWT token
    String token = jwtUtil.generateToken(
            users.getUserId(),
            users.getUsername(),
            role
    );

    // Step 5: Return login response
    return new LoginResponseDTO(
            "Login Successful",
            users.getUserId(),
            users.getUsername(),
            role,
            token
    );

}
}
