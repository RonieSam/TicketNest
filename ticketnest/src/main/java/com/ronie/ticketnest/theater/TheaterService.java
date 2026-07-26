package com.ronie.ticketnest.theater;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.user.UserRepository;
import com.ronie.ticketnest.user.Users;

@Service
public class TheaterService {
	
	private final TheaterRepository theaterRepository;
	private final UserRepository userRepository;
	
	public TheaterService(TheaterRepository theaterRepository,UserRepository userRepository) {
		this.theaterRepository=theaterRepository;
		this.userRepository=userRepository;
	}
	
	public List<Theaters> getTheaters(){
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		String email=authentication.getName();
		Users user=userRepository.findByEmail(email);
		return theaterRepository.findAllByOwner(user);
	}
	
}
