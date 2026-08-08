package com.ronie.ticketnest.booking;

import java.util.List;

public record BookingCreationDTO(
		Long showId,
		List<Long> movieSeatIds,
		double amount
	) {

}
