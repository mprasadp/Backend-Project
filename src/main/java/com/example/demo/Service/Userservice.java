package com.example.demo.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.User;
import com.example.demo.Repository.UserRepository;

@Service
public class Userservice {
	
	private final UserRepository useRepository;
	private final EmailService emailService;
	
	public Userservice(UserRepository userRepository,EmailService emailService) {
		this.useRepository = userRepository;
		this.emailService = emailService;
	}
	
	//Register User
	public User registerUser(User user) {
		if(useRepository.existsByEmail(user.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		
		if(user.getRole()==null) {
			user.setRole(User.Role.PATIENT);
		}
		
		User saveUser = useRepository.save(user);
		
		emailService.sendEmail(saveUser.getEmail(), "Registration Successful",  
				"Welcome "+saveUser.getFullName()+"! Your account has been created successfully.");
		
		return saveUser;
	}
	
	//Get All Users
	public List<User> getAllUser(){
		return useRepository.findAll();
	}
	
	//Get User By Id
	public User getUserById(Long id) {
		return useRepository.findById(id)
				.orElseThrow(()->new RuntimeException("User Not Found"));
	}
	
	 // Get User By Email
	public User getUserByEmail(String email) {
		return useRepository.findByEmail(email)
				.orElseThrow(()->new RuntimeException("Email Not Found"));
	}
	
	//Delete User
	public String deleteUser(Long id) {
		User user = getUserById(id);
		useRepository.delete(user);
		return "User deleted successfully";
	}
	
	// check Mail
	public boolean emailExists(String email) {
		return useRepository.existsByEmail(email);
	}

}
