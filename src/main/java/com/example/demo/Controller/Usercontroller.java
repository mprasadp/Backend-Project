package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
    
    // Get User By Id 
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserByID(@PathVariable("id") Long id){
    	return ResponseEntity.ok(userSerivice.getUserById(id));
    }
    
    // Get User By Email
    @GetMapping("/email/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable("email") String email) {
        return ResponseEntity.ok(userSerivice.getUserByEmail(email));
    }
    
    // Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable("id") Long id) {
        return ResponseEntity.ok(userSerivice.deleteUser(id));
    }

    // Check Email
    @GetMapping("/check-email/{email}")
    public ResponseEntity<Boolean> checkEmail(@PathVariable("email") String email) {
        return ResponseEntity.ok(userSerivice.emailExists(email));
    }

}
