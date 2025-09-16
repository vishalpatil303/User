package com.user.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.user.model.User;
import com.user.repository.UserRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserService {
	
	private final UserRepository userRepository;
	
	public User saveUser(User user) {
		User savedUser = null ;
		if(user.getId().equals(null) || user.getId().equals("")) {
		 savedUser = userRepository.save(user);
		} else {
		 User foundUser = userRepository.findById(user.getId()).get();
		 foundUser.setBio(user.getBio()!= null ? user.getBio() : foundUser.getBio());
		 foundUser.setPassword (user.getPassword()!= null ? user.getPassword() : foundUser.getPassword());
		 savedUser = userRepository.save(foundUser);
		}
		
		return savedUser;
	}

	
	public List<User> getAllUser(){
		return userRepository.findAll();
	}
}
