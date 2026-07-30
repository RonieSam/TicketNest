package com.ronie.ticketnest.theatre;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.security.CustomUserDetails;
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
	
	public List<TheatreResponse> getTheatreList(){
		CustomUserDetails user=getAuthenticatedUser();
		List<Theatres> theatres=theatreRepository.findAllByOwnerId(user.getId());
		return theatres.stream().map(TheatreMapper::toResponse).toList();
	}
	
	public TheatreResponse getThreatre(Long id) {
		CustomUserDetails user=getAuthenticatedUser();
		Theatres theatre=theatreRepository.findByOwnerIdAndId(user.getId(), id);
		if (theatre == null) {
		    throw new EntityNotFoundException("Theatre not found");
		}
		return TheatreMapper.toResponse(theatre);
	}
	
	public TheatreResponse createTheatre(CreateTheatreDTO theatreDto) {
		Users user=getAuthenticatedUserEntity();
		Theatres theatre=new Theatres(theatreDto.name(),theatreDto.city(),user,theatreDto.location(),theatreDto.capacity(),theatreDto.screenType(),theatreDto.seatsPerRow(),theatreDto.rows());
		Theatres saved = theatreRepository.save(theatre);
		return TheatreMapper.toResponse(saved);
	}
	
	public void deleteTheatre(long id) {
		CustomUserDetails user=getAuthenticatedUser();
		Theatres theatre = theatreRepository.findByOwnerIdAndId(user.getId(), id);

		if (theatre == null) {
		    throw new EntityNotFoundException("Theatre not found");
		}

		theatreRepository.delete(theatre);
		
	}
	
	private CustomUserDetails getAuthenticatedUser() {
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user=(CustomUserDetails) authentication.getPrincipal();
		return user;
	}
	
	private Users getAuthenticatedUserEntity() {
	    Long userId = getAuthenticatedUser().getId();
	    return userRepository.getReferenceById(userId);
	}
	
	

}
