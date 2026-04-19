package org.demo.project.controller;

import java.util.Map;

import org.demo.project.dto.User;
import org.demo.project.dto.UserLogin;
import org.demo.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class UserController {
	
	@Autowired
	UserService service;
	
	@GetMapping("/health")
	public Map<String, String> health() {
	    return Map.of("status", "UP");
	}
	
	@PostMapping("/signup")
	public ResponseEntity<?> signup(@RequestBody User user){
		if (service.saveUser(user)) {
	        return new ResponseEntity<>(Map.of("message","User Created"),HttpStatus.CREATED);
	    } else {
	        return new ResponseEntity<>(Map.of("message","Email already exists"), HttpStatus.CONFLICT);
	    }
	}
	
//	@GetMapping("/login")
//	public ResponseEntity<?> login(@RequestBody UserLogin user){
//		String email = user.getEmail();
//		String password = user.getPassword();
//		Map<String,String> map = service.findByEmail(email, password);
//		
//	}
}
