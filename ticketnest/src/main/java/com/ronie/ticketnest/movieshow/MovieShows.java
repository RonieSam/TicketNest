package com.ronie.ticketnest.movieshow;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ronie.ticketnest.movie.Movies;
import com.ronie.ticketnest.theatre.Theatres;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;



@Entity
public class MovieShows {
	@Id @GeneratedValue
	private Long id;
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "theatre_id", nullable = false)
	private Theatres theatre;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "movie_id", nullable = false)
	private Movies movie;
	private double  price;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	@OneToMany(
		    mappedBy = "movieShow",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true,
		    fetch = FetchType.LAZY
		)
		private List<MovieShowSeats> movieShowSeats = new ArrayList<>();
	public MovieShows(Theatres theatre, Movies movie, double price, LocalDateTime startTime, LocalDateTime endTime) {
		super();
		this.theatre = theatre;
		this.movie = movie;
		this.price = price;
		this.startTime = startTime;
		this.endTime = endTime;
	}
	
	public MovieShows() {}
	public Theatres getTheatre() {
		return theatre;
	}
	public void setTheatre(Theatres theatre) {
		this.theatre = theatre;
	}
	public Movies getMovie() {
		return movie;
	}
	public void setMovie(Movies movie) {
		this.movie = movie;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public LocalDateTime getStartTime() {
		return startTime;
	}
	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
	public LocalDateTime getEndTime() {
		return endTime;
	}
	public void setEndTime(LocalDateTime endTime) {
		this.endTime = endTime;
	}
	public List<MovieShowSeats> getMovieShowSeats() {
		return movieShowSeats;
	}
	public void setMovieShowSeats(List<MovieShowSeats> movieShowSeats) {
		this.movieShowSeats = movieShowSeats;
	}
	public Long getId() {
		return id;
	}
	
	
}
