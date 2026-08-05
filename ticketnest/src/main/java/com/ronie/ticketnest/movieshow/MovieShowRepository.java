package com.ronie.ticketnest.movieshow;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MovieShowRepository extends JpaRepository<MovieShows,Long>,JpaSpecificationExecutor<MovieShows>{
	
}
