package com.ronie.ticketnest.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.user.UserRepository;
import com.ronie.ticketnest.user.Users;


@Service
public class CustomUserDetailsService implements UserDetailsService{
	
	private final UserRepository userRepo;
	
	 public CustomUserDetailsService(UserRepository userRepo) {
	        this.userRepo = userRepo;
	 }
	 
	@Override
	public CustomUserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		 Users user=userRepo.findByEmail(email);
		 if(user==null) {
			 throw new UsernameNotFoundException("Email does not exist");
		 }
		 return new CustomUserDetails(user);
	}	
	


}
