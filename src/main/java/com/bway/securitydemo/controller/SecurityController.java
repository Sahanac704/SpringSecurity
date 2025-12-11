package com.bway.securitydemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SecurityController {

	@GetMapping("/")
	public String index() {
		return "Index page";
	}
	
	@GetMapping("/welcome")
	public String welcome() {
		return "Welcome page";
	}
	
	//@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/admin")
	public String admin() {
		return "Admin page";
	}
	
	@PostMapping("/admin")
	public String postadmin() {
		return "Post Admin Page";
	}
	
	@GetMapping("/admin/edit")
	public String editadmin() {
		return "Edit Admin Page";
	}
	
	//@PreAuthorize("hasRole('CUSTOMER')")
	@GetMapping("/customer")
	public String customer() {
		return "Customer page";
	}
}
