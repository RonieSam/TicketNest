package com.ronie.ticketnest.booking;

import java.util.ArrayList;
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
import com.ronie.ticketnest.redis.RedisService;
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
	private final RedisService redisService;

	public BookingService(RedisService redisService, BookingSeatRepository bookingSeatRepository,
			MovieShowSeatsRepository movieShowSeatRepository, BookingRepository bookingRepository,
			UserRepository userRepository, MovieShowRepository movieShowRepository) {
		this.bookingRepository = bookingRepository;
		this.userRepository = userRepository;
		this.movieShowRepository = movieShowRepository;
		this.bookingSeatRepository = bookingSeatRepository;
		this.movieShowSeatRepository = movieShowSeatRepository;
		this.redisService = redisService;

	}

	@Transactional
	public BookingResponse createBooking(BookingCreationDTO request) {
		Users user = getAuthenticatedUserEntity();
		MovieShows show = movieShowRepository.findById(request.showId())
				.orElseThrow(() -> new EntityNotFoundException("show not found"));
		double calculatedPrice = show.getPrice() * request.movieSeatIds().size() * 1.10;
		if (calculatedPrice > request.amount())
			throw new InsufficientAmountException("amount not sufficient");
		Bookings booking = new Bookings(user, show, calculatedPrice);
		List<MovieShowSeats> seats = movieShowSeatRepository.findAllByIdInAndMovieShowIdAndStatus(
				request.movieSeatIds(), request.showId(), MovieShowSeatStatus.AVAILABLE);
		if (seats.size() != request.movieSeatIds().size())
			throw new IllegalArgumentException("one or more seats are not avaiable");

		seats.forEach((seat) -> {
			if (!redisService.isLockedUser(seat.getId(), request.showId(), user.getId()))
				throw new IllegalArgumentException("one or more seats are not avaiable");
		});

		seats.forEach(seat -> {
			seat.setStatus(MovieShowSeatStatus.BOOKED);
		});

		seats.forEach(seat -> redisService.deleteLock(seat.getId(), request.showId()));
		bookingRepository.save(booking);
		List<BookingSeats> bookedSeats = seats.stream().map(seat -> new BookingSeats(booking, seat)).toList();
		booking.setSeats(bookedSeats);
		bookingSeatRepository.saveAll(bookedSeats);
		return BookingMapper.toResponse(booking);
	}

	public List<BookingResponse> getBookings() {
		Users user = getAuthenticatedUserEntity();
		List<Bookings> bookings = bookingRepository.findAllByUser(user);
		return bookings.stream().map(BookingMapper::toResponse).toList();
	}

	public BookingResponse getBooking(Long id) {
		Users user = getAuthenticatedUserEntity();
		Bookings booking = bookingRepository.findByIdAndUser(id, user);
		if (booking == null)
			throw new EntityNotFoundException("booking not found");
		return BookingMapper.toResponse(booking);
	}

	public void lockSeats(LockSeatDTO request) {
		Users user = getAuthenticatedUserEntity();
		List<MovieShowSeats> seats = movieShowSeatRepository.findAllByIdInAndMovieShowIdAndStatus(request.seatIds(),
				request.movieShowId(), MovieShowSeatStatus.AVAILABLE);
		if (seats.size() != request.seatIds().size())
			throw new IllegalArgumentException("one or more seats are not avaiable");
		List<Long> lockedSeats = new ArrayList<>();
		try {

			seats.forEach(seat -> {
				if (!redisService.lockSeat(seat.getId(), request.movieShowId(), user.getId())
						&& !redisService.isLockedUser(seat.getId(), request.movieShowId(), user.getId())) {
					throw new IllegalArgumentException("one or more seats are not avaiable");
				} else {
					lockedSeats.add(seat.getId());
				}
			});
		} catch (RuntimeException e) {
			lockedSeats.forEach((id) -> redisService.deleteLock(id, request.movieShowId()));
			throw new IllegalArgumentException("one or more seats are not avaiable");
		}
	}

	@Transactional
	public void cancelBooking(Long id) {
		Users user = getAuthenticatedUserEntity();
		Bookings booking = bookingRepository.findByIdAndUser(id, user);
		if (booking == null)
			throw new EntityNotFoundException("booking not found");
		if (booking.getStatus() == BookingStatus.CANCELED) {
			throw new IllegalStateException("Booking already canceled");
		}
		booking.getSeats().forEach(seat -> seat.getMovieShowSeat().setStatus(MovieShowSeatStatus.AVAILABLE));
		booking.setStatus(BookingStatus.CANCELED);
	}

	private CustomUserDetails getAuthenticatedUser() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();
		return user;
	}

	private Users getAuthenticatedUserEntity() {
		Long userId = getAuthenticatedUser().getId();
		return userRepository.getReferenceById(userId);
	}
}
