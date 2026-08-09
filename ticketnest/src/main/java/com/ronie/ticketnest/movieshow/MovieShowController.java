package com.ronie.ticketnest.movieshow;

import java.net.URI;
import java.nio.file.AccessDeniedException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MovieShowController {
	private final MovieShowService movieShowService;
	private final MovieShowSeatService movieShowSeatService;
	
	
	MovieShowController(MovieShowService movieShowService,MovieShowSeatService movieShowSeatService){
		this.movieShowService=movieShowService;
		this.movieShowSeatService=movieShowSeatService;
	}
	
	@GetMapping("/shows/{id}")
	public ResponseEntity<MovieShowResponse> get(@PathVariable Long id){
		MovieShowResponse show=movieShowService.getMovieShow(id);
		return ResponseEntity.ok()
				.body(show);
	}
	
	@PostMapping("/theatre/shows")
	public ResponseEntity<MovieShowResponse> create(@RequestBody MovieShowCreationDTO request) throws AccessDeniedException{
		MovieShowResponse  show=movieShowService.createMovieShow(request);
		URI location=URI.create("/shows/"+show.id());
		return ResponseEntity.created(location)
				.body(show);
	}
	
	@GetMapping("/shows")
	public ResponseEntity <List<MovieShowResponse>> search(@ModelAttribute MovieShowSearchRequest request){
		List <MovieShowResponse> shows=movieShowService.searchMovieShows(request);
		return ResponseEntity.ok()
				.body(shows);
	}
	
	@DeleteMapping("/theatre/shows/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) throws AccessDeniedException{
		movieShowService.deleteMovieShow(id);
		return ResponseEntity.noContent().build();
	}
	
	@GetMapping("shows/seats/{id}")
	public ResponseEntity<List<MovieShowSeatResponse>> getSeatLayout(@PathVariable Long id){
		List<MovieShowSeatResponse> seats=movieShowSeatService.getSeats(id);
		return ResponseEntity.ok()
				.body(seats);
	}
	
}
