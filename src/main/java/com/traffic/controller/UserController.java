package com.traffic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.traffic.model.User;
import com.traffic.repository.UserRepository;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController{
	
	
	@Autowired
	private UserRepository userRepository;
	
	//register api>>
	@PostMapping("/register")	
	public User register(@RequestBody User user)
	{
		return userRepository.save(user);
		
	}
	
	
	//get all users 
	@GetMapping
	public List<User>getAllUsers()
	{
		return userRepository.findAll();
		
	}
	
	//Login api
	@PostMapping("/login")
	public String login(@RequestBody User loginRequest)
	{
		User user = userRepository.findByEmail(loginRequest.getEmail());
		if (user != null && user.getPassword().equals(loginRequest.getPassword())) {
			
			return "Login successful! Welcome, "+user.getName();
		}
		else {
			return"Invalid email or password";
		}
		
	}
	
}
