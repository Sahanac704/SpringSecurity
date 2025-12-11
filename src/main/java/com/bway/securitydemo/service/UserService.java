package com.bway.securitydemo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.bway.securitydemo.model.User;
import com.bway.securitydemo.repository.UserRepository;

@Service
public class UserService implements UserDetailsService{

	@Autowired
	private UserRepository userRepo;
	
	public void signup(User user) {
		
		userRepo.save(user);
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User usr = userRepo.findByUsername(username);
		
		org.springframework.security.core.userdetails.User u = new org.springframework.security.core.userdetails.User(
				usr.getUsername(),
				usr.getPassword(),
				List.of(new SimpleGrantedAuthority("Role_"+usr.getRole()))
				);
				
		
		return u;
	}
}
