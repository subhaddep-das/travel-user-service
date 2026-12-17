package com.travel.user.main.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.travel.user.main.dto.RegisterRequest;
import com.travel.user.main.dto.UserProfileResponse;
import com.travel.user.main.entity.User;
import com.travel.user.main.entity.UserProfiles;
import com.travel.user.main.repository.UserProfilesRepository;
import com.travel.user.main.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	
	private final UserRepository userRepository;
	private final  UserProfilesRepository userProfilesRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, UserProfilesRepository userProfilesRepository, PasswordEncoder passwordEncoder) {
		this.userRepository=userRepository;
		this.userProfilesRepository=userProfilesRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	
	@Transactional
	public String register(RegisterRequest registerRequest) {
		
		User user = new User();
		UserProfiles userProfiles = new UserProfiles();
		user.setEmail(registerRequest.email());
		user.setPassword(passwordEncoder.encode(registerRequest.password()));
		userProfiles.setFirstName(registerRequest.firstName());
		userProfiles.setLastName(registerRequest.lastName());
		userProfiles.setContact(registerRequest.contact());
		userProfiles.setUser(user);
		user.setUserProfiles(userProfiles);
		
		if(userRepository.existsByEmail(user.getEmail()))
			throw new RuntimeException("User alredy Exists");
		userRepository.save(user);
		
		return "User Registered Successfully";		
	}
	
	@Transactional
	public UserProfileResponse getUserProfileDetails(long id) {
		
		UserProfiles details = userProfilesRepository.findById(id)
													.orElseThrow(()->new RuntimeException("User Not Found"));
		
		return new UserProfileResponse(details.getFirstName(), details.getLastName(), details.getContact());
	}


}
