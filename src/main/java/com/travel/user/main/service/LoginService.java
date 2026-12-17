package com.travel.user.main.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.travel.user.main.dto.LoginRequest;

@Service
public class LoginService {
	
	private AuthenticationManager authenticationManager;
	private JwtService jwtService;

	LoginService(AuthenticationManager authenticationManager,JwtService jwtService) {
		this.authenticationManager = authenticationManager;
		this.jwtService=jwtService;
	}
	
	public String login(LoginRequest loginRequest) {
		
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequest.email(), loginRequest.password()));
		
		CustomUserDetails userDetails =
	            (CustomUserDetails) authentication.getPrincipal();

	    return jwtService.generateToken(userDetails);
		
	}

}
