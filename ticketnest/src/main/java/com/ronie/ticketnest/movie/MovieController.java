package com.ronie.ticketnest.movie;

import java.net.URI;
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
public class MovieController {
	
	private final MovieService movieService;
	
	MovieController(MovieService movieService){
		this.movieService=movieService;
	}
	
	@GetMapping("/movies")
	public ResponseEntity<List<MovieResponse>> searchMovies(@ModelAttribute MovieSearchRequest movieSearchRequest){
		List<MovieResponse>  movies=movieService.search(movieSearchRequest);
		return ResponseEntity.ok()
				.body(movies);
	}
	
	@GetMapping("/movies/{id}")
	public ResponseEntity<MovieResponse> getMovie(@PathVariable  Long id){
		MovieResponse movie=movieService.getMovie(id);
		return ResponseEntity.ok()
				.body(movie);
	}
	
	@PostMapping("/admin/movies")
	public ResponseEntity<MovieResponse> addMovie(@RequestBody  MovieCreationDTO movieCreationDto){
		MovieResponse movie=movieService.createMovie(movieCreationDto);
		URI location=URI.create("/movies/"+movie.id());
		return ResponseEntity.created(location)
				.body(movie);
	}
	
	@DeleteMapping("/admin/movies/{id}")
	public ResponseEntity<Void>deleteMovie(@PathVariable Long id){
		movieService.deleteMovie(id);
		return ResponseEntity.noContent().build();
	}
}
