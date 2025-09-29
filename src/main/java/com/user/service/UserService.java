package com.user.service;

import java.util.List;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.user.model.User;
import com.user.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public User saveUser(User user) {
		if(!(user.getPassword()== null)) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		}
		User savedUser = null ;
		if(user.getId()==null) {
		 savedUser = userRepository.save(user);
		} else {
		 User foundUser = userRepository.findById(user.getId()).get();
		 foundUser.setBio(user.getBio()!= null ? user.getBio() : foundUser.getBio());
		 foundUser.setFirstName(user.getFirstName()!= null ? user.getFirstName() : foundUser.getFirstName());
		 foundUser.setPassword (user.getPassword()!= null ? user.getPassword() : foundUser.getPassword());
		 savedUser = userRepository.save(foundUser);
		}
		
		return savedUser;
	}

	
	public List<User> getAllUser(){
		return userRepository.findAll();
	}
}
