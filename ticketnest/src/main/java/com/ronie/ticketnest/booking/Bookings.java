package com.ronie.ticketnest.booking;

import java.time.LocalDateTime;
import java.util.List;

import com.ronie.ticketnest.movieshow.MovieShowSeats;
import com.ronie.ticketnest.movieshow.MovieShows;
import com.ronie.ticketnest.user.Users;

public class Bookings {
	private long id;
	private Users user;
	private MovieShows event;
	private List<MovieShowSeats> seats;
	private double amount;
	private LocalDateTime createdAt;
	
	
}
