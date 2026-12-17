package com.travel.user.main.service;

import java.security.PrivateKey;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;

@Component
public class JwtService {

	private final PrivateKey privateKey;

	public JwtService(PrivateKey privateKey) {
		this.privateKey = privateKey;
	}

	@Value("${jwt.expiration}")
	private long expiration;

	public String generateToken(CustomUserDetails customUserDetails) {

		return Jwts.builder()
				.subject(String.valueOf(customUserDetails.getId()))
				.claim("email", customUserDetails.getUsername())
				.issuedAt(new Date())
				.expiration(new Date(new Date().getTime() + expiration))
				.signWith(privateKey, Jwts.SIG.RS256)
				.compact(); 
	}

}
