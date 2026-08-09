package com.ronie.ticketnest.movieshow;

import org.springframework.beans.factory.annotation.Autowired;

import com.ronie.ticketnest.redis.RedisService;

public class MovieShowMapper {
	
	
	
	public static MovieShowResponse toResponse(MovieShows show) {
		return new MovieShowResponse(
					show.getId(),
					show.getTheatre().getId(),
					show.getMovie().getId(),
					show.getPrice(),
					show.getStartTime(),
					show.getEndTime()
				);
	}
	
	public static MovieShowSeatResponse toResponse(MovieShowSeats seat,MovieShowSeatStatus status,Long lockExpiresIn) {
		return new MovieShowSeatResponse(
					seat.getId(),
					seat.getColumnNumber(),
					seat.getRowNumber(),
					seat.getLabel(),
					seat.getMovieShow().getId(),
					seat.getStatus()==MovieShowSeatStatus.BOOKED?seat.getStatus():status,
					status!=MovieShowSeatStatus.LOCKED?0:lockExpiresIn
				);
	}
}
