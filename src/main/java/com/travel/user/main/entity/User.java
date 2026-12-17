package com.travel.user.main.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;


@Entity
@Table(name="User")
public class User {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	@Email
	@Column(nullable=false)
	private String email;
	@Column(nullable=false)
	private String password;
	
	
	@OneToOne(mappedBy="user", cascade=CascadeType.ALL)
	UserProfiles userProfiles;
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public UserProfiles getUserProfiles() {
		return userProfiles;
	}

	public void setUserProfiles(UserProfiles userProfiles) {
		this.userProfiles = userProfiles;
	}

	
	
}
