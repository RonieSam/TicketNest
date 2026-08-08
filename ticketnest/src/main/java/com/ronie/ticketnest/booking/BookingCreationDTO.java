package com.ronie.ticketnest.booking;

import java.util.List;

public record BookingCreationDTO(
		Long movieId,
		List<Long> movieSeatIds,
		double amount
	) {

}
