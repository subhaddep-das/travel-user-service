package com.travel.user.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travel.user.main.entity.UserProfiles;

public interface UserProfilesRepository extends JpaRepository<UserProfiles, Long> {

	Optional<UserProfiles> findById(long id);

		
}
