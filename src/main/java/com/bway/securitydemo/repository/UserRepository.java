package com.bway.securitydemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bway.securitydemo.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {
	
	User findByUsername(String un);

}
