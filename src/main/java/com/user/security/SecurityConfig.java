package com.user.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
	@Bean
	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity httpSecurity) throws Exception
	{
		
		httpSecurity.authorizeHttpRequests(request-> request.requestMatchers("/hello").permitAll()
			.anyRequest().authenticated());
		httpSecurity.csrf(c-> c.disable());
		httpSecurity.cors(c->c.disable());
		/*
		 * httpSecurity.authorizeHttpRequests(r->r.requestMatchers(HttpMethod.POST,
		 * "/api/users/*").permitAll() .anyRequest().authenticated());
		 */
		httpSecurity.httpBasic(Customizer.withDefaults());
		httpSecurity.formLogin(Customizer.withDefaults());
		return httpSecurity.build();
	}
	
	@Bean
	public PasswordEncoder getEncoder() {
		return new BCryptPasswordEncoder();
	}

}
