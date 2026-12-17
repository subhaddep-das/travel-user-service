package com.travel.user.main.controller;

import org.springframework.web.bind.annotation.RestController;

import com.travel.user.main.dto.RegisterRequest;
import com.travel.user.main.dto.UserProfileResponse;
import com.travel.user.main.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/public")
public class UserController {
	
	private UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}


	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody RegisterRequest registerRequest){
		
		String response = userService.register(registerRequest);
		return ResponseEntity.status(HttpStatus.CREATED)
	            .body(response);
	}
	
	@GetMapping("/user-profile/{id}")
	public ResponseEntity<UserProfileResponse> getProfiles(@PathVariable long id) {
		
		UserProfileResponse response = userService.getUserProfileDetails(id);
		
		return ResponseEntity.ok(response);
		
	}

}
