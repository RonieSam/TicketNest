package com.ronie.ticketnest.movieshow;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class MovieShowSeats {
	@Id @GeneratedValue
	private Long id;
	private int rowNumber;
	private int columnNumber;
	private String label;
	
	@ManyToOne(optional=false)
	@JoinColumn(name="movie_show_id",nullable=false)
	private MovieShows movieShow;
	@Enumerated(EnumType.STRING)
	private MovieShowSeatStatus status;
	public MovieShowSeats(int rowNumber, int columnNumber, String label, MovieShows movieShow) {
		super();
		this.rowNumber = rowNumber;
		this.columnNumber = columnNumber;
		this.label = label;
		this.movieShow = movieShow;
		this.status=MovieShowSeatStatus.AVAILABLE;
	}
	
	public MovieShowSeats() {}
	public int getRowNumber() {
		return rowNumber;
	}
	
	public int getColumnNumber() {
		return columnNumber;
	}

	public String getLabel() {
		return label;
	}

	public MovieShows getMovieShow() {
		return movieShow;
	}

	public MovieShowSeatStatus getStatus() {
		return status;
	}
	public void setStatus(MovieShowSeatStatus status) {
		this.status = status;
	}
	public Long getId() {
		return id;
	}
	
	
	
	
}
