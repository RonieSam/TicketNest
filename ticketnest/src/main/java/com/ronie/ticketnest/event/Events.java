package com.ronie.ticketnest.event;

import java.time.LocalDateTime;
import java.util.List;

public class Events {
	private long id;
	private long venueId;
	private String organizerName;
	private String contactEmail;
	private double  price;
	private LocalDateTime startTime;
	private LocalDateTime endTime;
	private List<EventSeats> eventSeats;
}
