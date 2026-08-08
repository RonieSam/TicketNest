package com.ronie.ticketnest.booking;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ronie.ticketnest.user.Users;

public interface BookingRepository extends JpaRepository<Bookings,Long>{
	public List<Bookings> findAllByUser(Users user);
	public Bookings findByIdAndUser(Long id,Users user);

}
