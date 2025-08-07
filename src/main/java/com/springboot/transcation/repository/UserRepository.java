package com.springboot.transcation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.transcation.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
	
	boolean existsByEmail(String email);

}
