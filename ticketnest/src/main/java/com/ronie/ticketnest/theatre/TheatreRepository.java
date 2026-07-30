package com.ronie.ticketnest.theatre;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ronie.ticketnest.user.Users;

public interface TheatreRepository extends JpaRepository<Theatres,Long>{
	List<Theatres> findAllByOwnerId(Long ownerId);
	Theatres findByOwnerIdAndId(Long ownerId,long id);
}
