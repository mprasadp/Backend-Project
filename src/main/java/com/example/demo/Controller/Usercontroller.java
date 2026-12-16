package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.User;
import com.example.demo.Service.Userservice;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:5173")
public class Usercontroller {
	
	private final Userservice userSerivice;
	
	public Usercontroller(Userservice userSerivice) {
		this.userSerivice = userSerivice;
	}
	
	// Register User
    @PostMapping("/register")
	public ResponseEntity<User> registerUser(@RequestBody User user){
		User savedUser = userSerivice.registerUser(user);
		return new ResponseEntity<>(savedUser,HttpStatus.CREATED);
	}
    
    // Get All Users
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(userSerivice.getAllUser());
    }

}
