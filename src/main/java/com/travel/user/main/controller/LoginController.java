package com.travel.user.main.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travel.user.main.dto.LoginRequest;
import com.travel.user.main.service.LoginService;

@RestController
@RequestMapping("/login")
public class LoginController {
	
	final LoginService loginService;

	LoginController(LoginService loginService) {
		this.loginService = loginService;
	}
	
	@PostMapping
	public String login(@RequestBody LoginRequest loginRequest) {
		String response = loginService.login(loginRequest);
		return response;
	}

}
