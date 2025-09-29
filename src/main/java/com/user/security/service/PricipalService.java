package com.user.security.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.user.repository.UserRepository;
import com.user.security.model.Principal;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PricipalService implements UserDetailsService {
	
	private final UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
			UserDetails user = new Principal(repository.findByEmail(username).get());
		return user;
	}

}
