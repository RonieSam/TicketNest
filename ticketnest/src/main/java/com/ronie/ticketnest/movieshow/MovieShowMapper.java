package com.ronie.ticketnest.movieshow;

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
}
