package com.ronie.ticketnest.booking;

import java.time.LocalDateTime;
import java.util.List;

import com.ronie.ticketnest.event.EventSeats;
import com.ronie.ticketnest.event.Events;
import com.ronie.ticketnest.user.Users;

public class Bookings {
	private long id;
	private Users user;
	private Events event;
	private List<EventSeats> seats;
	private double amount;
	private LocalDateTime createdAt;
	
	
}
