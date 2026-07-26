package com.ronie.ticketnest.theatre;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ronie.ticketnest.user.Users;

public interface TheatreRepository extends JpaRepository<Theatres,Long>{
	List<Theatres> findAllByOwner(Users owner);
	Theatres findByOwnerAndId(Users owner,long id);
}
