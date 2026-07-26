package com.ronie.ticketnest.theatre;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.user.UserRepository;
import com.ronie.ticketnest.user.Users;

import jakarta.persistence.EntityNotFoundException;



@Service
public class TheatreService {
	
	private final TheatreRepository theatreRepository;
	private final UserRepository userRepository;
	
	public TheatreService(TheatreRepository theatreRepository,UserRepository userRepository) {
		this.theatreRepository=theatreRepository;
		this.userRepository=userRepository;
	}
	
	public List<TheatreResponse> getTheatres(){
		Users user=getAuthenticatedUser();
		List<Theatres> theatres=theatreRepository.findAllByOwner(user);
		return theatres.stream().map(TheatreMapper::toResponse).toList();
	}
	
	public TheatreResponse getThreatre(Long id) {
		Users user=getAuthenticatedUser();
		Theatres theatre=theatreRepository.findByOwnerAndId(user, id);
		if (theatre == null) {
		    throw new EntityNotFoundException("Theatre not found");
		}
		return TheatreMapper.toResponse(theatre);
	}
	
	public TheatreResponse createTheatre(CreateTheatreDTO theatreDto) {
		Users user=getAuthenticatedUser();
		Theatres theatre=new Theatres(theatreDto.name(),theatreDto.city(),user,theatreDto.location(),theatreDto.capacity(),theatreDto.screenType());
		Theatres saved = theatreRepository.save(theatre);
		return TheatreMapper.toResponse(saved);
	}
	
	public void deleteTheatre(long id) {
		Users user=getAuthenticatedUser();
		Theatres theatre = theatreRepository.findByOwnerAndId(user, id);

		if (theatre == null) {
		    throw new EntityNotFoundException("Theatre not found");
		}

		theatreRepository.delete(theatre);
		
	}
	
	private Users getAuthenticatedUser() {
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		String email=authentication.getName();
		Users user=userRepository.findByEmail(email);
		if(user==null)throw new UsernameNotFoundException("User not found");
		return user;
	}
	
	

}
