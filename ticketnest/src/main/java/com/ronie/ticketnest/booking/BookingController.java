package com.ronie.ticketnest.booking;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {
	
	private final  BookingService bookingService;
	
	public BookingController(BookingService bookingService) {
		this.bookingService=bookingService;
	}
	
	@PostMapping("/bookings")
	public ResponseEntity<BookingResponse> createBooking(@RequestBody BookingCreationDTO request){
		BookingResponse booking=bookingService.createBooking(request);
		URI location=URI.create("/bookings/"+booking.id());
		return ResponseEntity.created(location)
				.body(booking);
	}
	
	@PostMapping("/bookings/seat")
	public ResponseEntity<Void> lockSeats(@RequestBody LockSeatDTO request){
		bookingService.lockSeats(request);
		return ResponseEntity.ok().build();
	}
	
	@GetMapping("/bookings")
	public ResponseEntity<List<BookingResponse>> getBookings(){
		List<BookingResponse>  bookings=bookingService.getBookings();
		return ResponseEntity.ok()
				.body(bookings);
				
	}
	
	@GetMapping("/bookings/{id}")
	public ResponseEntity<BookingResponse> getBooking(@PathVariable Long id){
		BookingResponse booking=bookingService.getBooking(id);
		return ResponseEntity.ok()
				.body(booking);
	}
	
	
	@PutMapping("/bookings/{id}")
	public ResponseEntity<Void> cancelBooking(@PathVariable Long id){
		bookingService.cancelBooking(id);
		return ResponseEntity.noContent()
				.build();
	}
	
}
