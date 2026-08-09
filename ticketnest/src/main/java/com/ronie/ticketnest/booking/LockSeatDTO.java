package com.ronie.ticketnest.booking;

import java.util.List;

public record LockSeatDTO(
		Long movieShowId,
		List<Long> seatIds
		) {

}
