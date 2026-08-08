package com.ronie.ticketnest.booking;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.exception.InsufficientAmountException;
import com.ronie.ticketnest.movieshow.MovieShowRepository;
import com.ronie.ticketnest.movieshow.MovieShowSeatStatus;
import com.ronie.ticketnest.movieshow.MovieShowSeats;
import com.ronie.ticketnest.movieshow.MovieShowSeatsRepository;
import com.ronie.ticketnest.movieshow.MovieShows;
import com.ronie.ticketnest.security.CustomUserDetails;
import com.ronie.ticketnest.user.UserRepository;
import com.ronie.ticketnest.user.Users;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class BookingService {
	
	private final BookingRepository bookingRepository;
	private final UserRepository userRepository;
	private final MovieShowRepository movieShowRepository;
	private final MovieShowSeatsRepository movieShowSeatRepository;
	private final BookingSeatRepository bookingSeatRepository;
	
	
	public BookingService(BookingSeatRepository bookingSeatRepository,MovieShowSeatsRepository movieShowSeatRepository,BookingRepository bookingRepository,UserRepository userRepository,MovieShowRepository movieShowRepository) {
		this.bookingRepository=bookingRepository;
		this.userRepository=userRepository;
		this.movieShowRepository=movieShowRepository;
		this.bookingSeatRepository=bookingSeatRepository;
		this.movieShowSeatRepository=movieShowSeatRepository;
		
	}
	
	@Transactional
	public BookingResponse createBooking(BookingCreationDTO request) {
		Users user=getAuthenticatedUserEntity();
		MovieShows  show=movieShowRepository.findById(request.movieId()).orElseThrow(()->new EntityNotFoundException("show not found"));
		double calculatedPrice=show.getPrice()*request.movieSeatIds().size()*1.10;
		if(calculatedPrice>request.amount())throw new InsufficientAmountException("amount not sufficient");
		Bookings booking=new Bookings(user,show,calculatedPrice);
		List<MovieShowSeats> seats=movieShowSeatRepository.findAllByIdInAndMovieShowIdAndStatus(request.movieSeatIds(),request.movieId(),MovieShowSeatStatus.AVAILABLE);
		if(seats.size()!=request.movieSeatIds().size())throw  new IllegalArgumentException("one or more seats are not avaiable");
		
		seats.forEach(seat -> {
		    seat.setStatus(MovieShowSeatStatus.BOOKED);
		});
		bookingRepository.save(booking);
		List<BookingSeats> bookedSeats=seats.stream().map(seat->new BookingSeats(booking,seat)).toList();
		booking.setSeats(bookedSeats);
		bookingSeatRepository.saveAll(bookedSeats);
		return BookingMapper.toResponse(booking);
	}
	
	public List<BookingResponse> getBookings() {
		Users user=getAuthenticatedUserEntity();
		List<Bookings> bookings=bookingRepository.findAllByUser(user);
		return bookings.stream().map(BookingMapper::toResponse).toList();
	}
	
	public BookingResponse getBooking(Long id) {
		Users user=getAuthenticatedUserEntity();
		Bookings booking=bookingRepository.findByIdAndUser(id,user);
		if(booking==null)throw new EntityNotFoundException("booking not found");
		return BookingMapper.toResponse(booking);
	}
	
	
	@Transactional
	public void cancelBooking(Long id) {
		Users user=getAuthenticatedUserEntity();
		Bookings booking=bookingRepository.findByIdAndUser(id,user);
		if(booking==null)throw new EntityNotFoundException("booking not found");
		if (booking.getStatus() == BookingStatus.CANCELED) {
		    throw new IllegalStateException("Booking already canceled");
		}
		booking.getSeats().forEach(seat->seat.getMovieShowSeat().setStatus(MovieShowSeatStatus.AVAILABLE));
		booking.setStatus(BookingStatus.CANCELED);
	}
	
	private CustomUserDetails getAuthenticatedUser() {
		Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user=(CustomUserDetails) authentication.getPrincipal();
		return user;
	}
	
	private Users getAuthenticatedUserEntity() {
	    Long userId = getAuthenticatedUser().getId();
	    return userRepository.getReferenceById(userId);
	}
}
