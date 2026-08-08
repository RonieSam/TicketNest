
package com.ronie.ticketnest.booking;

import com.ronie.ticketnest.movieshow.MovieShowSeats;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BookingSeats {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Bookings booking;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_show_seat_id", nullable = false)
    private MovieShowSeats movieShowSeat;

	public BookingSeats(Bookings booking, MovieShowSeats movieShowSeat) {
		super();
		this.booking = booking;
		this.movieShowSeat = movieShowSeat;
	}
	
	public BookingSeats(){}

	public Long getId() {
		return id;
	}

	public Bookings getBooking() {
		return booking;
	}

	public MovieShowSeats getMovieShowSeat() {
		return movieShowSeat;
	}

}