package com.ronie.ticketnest.theater;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ronie.ticketnest.user.Users;

public interface TheaterRepository extends JpaRepository<Theaters,Long>{
	List<Theaters> findAllByOwner(Users owner);
}
