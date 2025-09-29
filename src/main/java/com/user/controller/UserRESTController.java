package com.user.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.user.model.User;
import com.user.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/api/users")
public class UserRESTController {
	
	private final UserService userService;
	
	@PostMapping
	public User saveUser(@RequestBody User user) {
		user =userService.saveUser(user);
		return user;
	}

	@GetMapping("/getAllUsers")
	public List<User> getAllUsers(){
		return userService.getAllUser();
	}
}
