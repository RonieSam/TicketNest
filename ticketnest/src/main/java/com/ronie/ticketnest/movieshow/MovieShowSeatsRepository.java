package com.ronie.ticketnest.movieshow;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


public interface MovieShowSeatsRepository extends JpaRepository<MovieShowSeats,Long>{

	List<MovieShowSeats> findAllByIdInAndMovieShowIdAndStatus(
		    List<Long> seatIds,
		    Long showId,
		    MovieShowSeatStatus status
		);
	
	List<MovieShowSeats> findAllByMovieShow(MovieShows show);

}
