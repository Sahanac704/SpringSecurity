package com.bway.securitydemo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.bway.securitydemo.service.UserService;

@Configuration
@EnableWebSecurity
//@EnableMethodSecurity //use to apply method level authorization
public class SecurityConfig {
	
	
	//------------Authentication--------------------
	//create bean/object for user config
//	@Bean
//	public UserDetailsService userConfig() {
//		
//		UserDetails u1 = User.builder()
//							 .username("Sana")
//							 .password(passwordEncoder().encode("1234"))
//							 .roles("ADMIN")
//							 .build();
//		
//		UserDetails u2 = User.builder()
//							 .username("Ram")
//							 .password(passwordEncoder().encode("1234"))
//							 .roles("CUSTOMER")
//							 .build();
//		
//	
//		return new  InMemoryUserDetailsManager(u1,u2);
//	}
	
	@Autowired
	private UserService userService;
	
	@Bean
	public DaoAuthenticationProvider  userCongigWithDb() {
		
		DaoAuthenticationProvider userDetails = new DaoAuthenticationProvider();
		
		userDetails.setUserDetailsService(userService);
		userDetails.setPasswordEncoder(passwordEncoder());
		
		return userDetails;
	}
	//------------Authorization---------------------
	//create bean for httpRequest config
	
	@Bean
	public SecurityFilterChain requestConfig(HttpSecurity request) throws Exception {
		
		request.authorizeHttpRequests(req -> req
				
						.requestMatchers("/login").permitAll()
						.requestMatchers("/user/**").permitAll()
						.requestMatchers("/admin/**").hasRole("ADMIN") //  /admin/444/abc/dfdf
						.requestMatchers("/customer/**").hasRole("CUSTOMER")
						.anyRequest().permitAll()
				)
		
		.formLogin (lf -> lf
				.loginPage("/user/login")
				.loginProcessingUrl("/login")
				.defaultSuccessUrl("/welcome")
				.permitAll()
				)
		
		.logout(lg -> lg
				.logoutUrl("/logout")
				
				);
		
		return request.csrf().disable().build();
	}
	
	
	//bean for password Encoder
	@Bean
	public PasswordEncoder passwordEncoder() {
		
		return new BCryptPasswordEncoder();
	}

}
