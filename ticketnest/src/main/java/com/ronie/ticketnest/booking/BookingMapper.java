package com.ronie.ticketnest.booking;


import com.ronie.ticketnest.movie.MovieMapper;
import com.ronie.ticketnest.movieshow.MovieShowMapper;
import com.ronie.ticketnest.theatre.TheatreMapper;

public class BookingMapper {
	public static BookingResponse toResponse(Bookings booking) {
		return new BookingResponse(
					booking.getId(),
					booking.getStatus(),
					MovieMapper.toResponse(booking.getMovieShow().getMovie()),
					TheatreMapper.toResponse(booking.getMovieShow().getTheatre()),
					MovieShowMapper.toResponse(booking.getMovieShow()),
					booking.getSeats().stream().map(seat->seat.getMovieShowSeat().getLabel()).toList(),
					booking.getAmount(),
					booking.getBookedAt()
				);
//		Long bookingId,
//        BookingStatus status,
//        MovieResponse movie,
//        TheatreResponse theatre,
//        MovieShowResponse show,
//        List<String> seats,
//        double amount,
//        LocalDateTime bookedAt
	}
}
