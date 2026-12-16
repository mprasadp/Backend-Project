package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;

@Service
public class Userservice {
	
	private final UserRepository useRepository;
	
	public Userservice(UserRepository userRepository) {
		this.useRepository = userRepository;
	}
	
	//Register User
	public User registerUser(User user) {
		if(useRepository.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		if(user.getRole()==null) {
			user.setRole(User.Role.PATIENT);
		}
		
		return useRepository.save(user);
	}
	
	//Get All Users
	public List<User> getAllUser(){
		return useRepository.findAll();
	}

}
