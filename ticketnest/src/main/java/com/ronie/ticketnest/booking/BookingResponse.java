package com.ronie.ticketnest.booking;

import com.ronie.ticketnest.movieshow.MovieShows;
import com.ronie.ticketnest.user.Users;

public record BookingResponse(
		Long id,
		Users user,
		MovieShows show,
		double amount,
		BookingStatus status
	) {

}
