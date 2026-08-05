package com.ronie.ticketnest.theatre;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TheatreController {
	
	private  final TheatreService theatreService;
	
	public TheatreController(TheatreService theatreService){
		this.theatreService=theatreService;
	}
	@GetMapping("/theatres")
	public ResponseEntity<List<TheatreResponse>> getTheatreList() {
		List<TheatreResponse> theatres=theatreService.getTheatreList();
		return ResponseEntity.ok()
				.body(theatres);
	}
	
	@GetMapping("/theatres/{id}")
	public ResponseEntity<TheatreResponse> getTheatre(@PathVariable Long id){
		TheatreResponse theatre=theatreService.getThreatre(id);
		return ResponseEntity.ok()
				.body(theatre);
	}
	
	@PostMapping("/theatres")
	public ResponseEntity<TheatreResponse> createTheatre(@RequestBody CreateTheatreDTO theatreDTO){
		TheatreResponse  theatre=theatreService.createTheatre(theatreDTO);
		URI location=URI.create("/theatres/get/"+theatre.id());
		return ResponseEntity.created(location)
				.body(theatre);
	}
	
	@DeleteMapping("/theatres/{id}")
	public ResponseEntity<Void> deleteTheatre(@PathVariable Long id){
		theatreService.deleteTheatre(id);
		return  ResponseEntity.noContent().build();
	}
	
}
