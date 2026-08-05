package com.ronie.ticketnest.movieshow;

import java.time.LocalDateTime;
import java.util.List;

import com.ronie.ticketnest.theatre.Theatres;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;


@Entity
public class MovieShows {
	@Id @GeneratedValue
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "theatre_id", nullable = false)
	private Theatres theatre;
	
	@Email @NotEmpty
	private String contactEmail;
	@NotNull
	private double  price;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
//	private List<MovieShowSeats> eventSeats;
	
	
}
