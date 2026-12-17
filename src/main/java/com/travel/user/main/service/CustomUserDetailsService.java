package com.travel.user.main.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.travel.user.main.entity.User;
import com.travel.user.main.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	private User user;
	private UserRepository userRepository;

	public CustomUserDetailsService(UserRepository userRepository) {
		this.userRepository=userRepository;
	}
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		user = userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("User not exists"));		
			
		return new CustomUserDetails(user);
	}

}
