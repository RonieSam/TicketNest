package com.ronie.ticketnest.booking;

public class BookingMapper {
	public static BookingResponse toResponse(Bookings booking) {
		return new BookingResponse(
					booking.getId(),
					booking.getUser(),
					booking.getMovieShow(),
					booking.getAmount(),
					booking.getStatus()
				);
				
	}
}
