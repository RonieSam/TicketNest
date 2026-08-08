package com.ronie.ticketnest.booking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.ronie.ticketnest.movieshow.MovieShows;
import com.ronie.ticketnest.user.Users;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotNull;


@Entity
public class Bookings {
	@Id @GeneratedValue
	private Long id;
	@NotNull
	@ManyToOne
	@JoinColumn(name="user_id")
	private Users user;
	@NotNull
	@ManyToOne
	@JoinColumn(name="movie_show_id")
	private MovieShows movieShow;
	
	@OneToMany(mappedBy="booking",
		    cascade = CascadeType.ALL,
		    orphanRemoval = true
		)
	private List<BookingSeats> seats = new ArrayList<>();
	
	private double amount;
	private LocalDateTime bookedAt;
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	public Bookings(@NotNull Users user, @NotNull MovieShows movieShow,double amount) {
		super();
		this.user = user;
		this.movieShow = movieShow;
		this.amount = amount;
		this.status=BookingStatus.COMPLETED;
	}
	
	public Bookings(){}
	
	@PrePersist
	public void setDate() {
		bookedAt=LocalDateTime.now();
	}

	public List<BookingSeats> getSeats() {
		return seats;
	}

	public void setSeats(List<BookingSeats> seats) {
		this.seats = seats;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public Users getUser() {
		return user;
	}

	public MovieShows getMovieShow() {
		return movieShow;
	}

	public LocalDateTime getBookedAt() {
		return bookedAt;
	}
	
	
	
}
