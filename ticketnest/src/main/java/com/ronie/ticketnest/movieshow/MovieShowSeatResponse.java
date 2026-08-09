package com.ronie.ticketnest.movieshow;



public record MovieShowSeatResponse (
		Long id,
		int rowNumber,
		int columnNumber,
		String label,
		Long movieShowid,
		MovieShowSeatStatus status,
		Long lockExpiresIn
	){
	
}
//Long id;
//private int rowNumber;
//private int columnNumber;
//private String label;
//@ManyToOne(optional=false)
//@JoinColumn(name="movie_show_id",nullable=false)
//private MovieShows movieShow;
//@Enumerated(EnumType.STRING)
//private MovieShowSeatStatus status;