package org.demo.project.service;

import java.util.Map;
import java.util.Optional;

import org.demo.project.dto.User;
import org.demo.project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

	@Autowired
	UserRepository repository;

	public boolean saveUser(User user) {
		Optional<User> optional = repository.findById(user.getEmail());

		if (optional.isEmpty()) {
			repository.save(user);
			return true;
		}
		return false;
	}
	
	public Map<String, String> findByEmail(String email,String password) {
		Optional<User> optional = repository.findById(email);
		if(optional.isPresent()) {
			User user = optional.get();
			if(user.getPassword().equals(password)) {
				return Map.of("message","Login Success");
			}
			return Map.of("message","Incorrect Password");
		}
		return Map.of("message","Not a registered user");
	}
}
