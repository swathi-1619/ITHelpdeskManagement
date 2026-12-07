package com.helpdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.helpdesk.entity.Role;
import com.helpdesk.entity.Users;

public interface UsersRepository extends JpaRepository<Users, Integer>{
	Users findByUsername(String username);
	
	List<Users> findByRole(Role role);
}
