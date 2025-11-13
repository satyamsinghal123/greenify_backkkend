package com.backend.backkend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.backend.backkend.entity.UserEntity;
import com.backend.backkend.repository.UserRepository;

@RestController
public class UserController {
	
	@Autowired
	UserRepository userRepo;
	
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

	@PostMapping("/register")
	public UserEntity register(@RequestBody UserEntity user) {
		user.setPassword(encoder.encode(user.getPassword()));
		userRepo.save(user);
		return user;
	}
	
	
	@PostMapping("/login")
	public String login(@RequestBody UserEntity user) {
	    UserEntity existingUser = userRepo.findByEmail(user.getEmail());
	    
	    if (existingUser == null) {
	        return "User not found";
	    }

	    boolean passwordMatch = encoder.matches(user.getPassword(), existingUser.getPassword());

	    if (passwordMatch) {
	        return "Login successful";
	    } else {
	        return "Invalid password";
	    }
	}

	
	
}
