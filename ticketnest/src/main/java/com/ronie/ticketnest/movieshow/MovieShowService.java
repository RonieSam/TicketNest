package com.ronie.ticketnest.movieshow;

import java.nio.file.AccessDeniedException;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.movie.MovieRepository;
import com.ronie.ticketnest.movie.Movies;
import com.ronie.ticketnest.security.CustomUserDetails;
import com.ronie.ticketnest.theatre.TheatreRepository;
import com.ronie.ticketnest.theatre.Theatres;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;



@Service
public class MovieShowService {
	
	private final MovieShowSeatService movieShowSeatService;
	private final MovieShowRepository movieShowRepository;
	private final TheatreRepository theatreRepository;
	private final MovieRepository movieRepository;
	
	MovieShowService(MovieShowSeatService movieShowSeatService,MovieShowRepository movieShowRepository,TheatreRepository theatreRepository,MovieRepository movieRepository){
		this.movieShowRepository=movieShowRepository;
		this.movieShowSeatService=movieShowSeatService;
		this.movieRepository=movieRepository;
		this.theatreRepository=theatreRepository;
	}
	
	@Transactional
	public MovieShowResponse createMovieShow(MovieShowCreationDTO movieShowCreationDTO) throws AccessDeniedException {
		Movies movie=movieRepository.findById(movieShowCreationDTO.movieId()).orElseThrow(()->new EntityNotFoundException("movie not found"));
		Theatres theatre=theatreRepository.findById(movieShowCreationDTO.theatreId()).orElseThrow(()->new EntityNotFoundException("theatre not found"));
		CustomUserDetails user=getAuthenticatedUser();
		if (!user.getId().equals(theatre.getOwner().getId())) {
		    throw new AccessDeniedException("You are not authorized to modify this theatre.");
		}		
		MovieShows show=new MovieShows(theatre,movie,movieShowCreationDTO.price(),movieShowCreationDTO.startTime(),movieShowCreationDTO.endTime());
		movieShowRepository.save(show);
		List<MovieShowSeats> seats=movieShowSeatService.createSeatLayout(theatre.getRows(), theatre.getSeatsPerRow(), show);
		show.setMovieShowSeats(seats);
		return MovieShowMapper.toResponse(show);
	}
	
	
	public MovieShowResponse getMovieShow(Long id) {
		MovieShows show=movieShowRepository.findById(id).orElseThrow(()->new EntityNotFoundException("movie show  not found"));
		return MovieShowMapper.toResponse(show);
	}
	
	public List<MovieShowResponse> searchMovieShows(MovieShowSearchRequest request){
		List<MovieShows> shows=movieShowRepository.findAll(MovieShowSpecification.search(request));
		return shows.stream().map(MovieShowMapper::toResponse).toList();
	}
	
	@Transactional
	public void deleteMovieShow(Long id) throws AccessDeniedException {
		
		MovieShows show=movieShowRepository.findById(id).orElseThrow(()->new EntityNotFoundException("show not found"));
		CustomUserDetails user=getAuthenticatedUser();
		if (!user.getId().equals(show.getTheatre().getOwner().getId())) {
		    throw new AccessDeniedException("You are not authorized to modify this theatre.");
		}
		movieShowRepository.delete(show);
	}
	
	
	private CustomUserDetails getAuthenticatedUser() {
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user=(CustomUserDetails) authentication.getPrincipal();
		return user;
	}
	
}
