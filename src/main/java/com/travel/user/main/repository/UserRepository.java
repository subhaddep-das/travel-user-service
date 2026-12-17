package com.travel.user.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.travel.user.main.entity.User;
import com.travel.user.main.entity.UserProfiles;

public interface UserRepository extends JpaRepository<User, Long>{
   
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);
	Optional<UserProfiles> findById(long id);
}
