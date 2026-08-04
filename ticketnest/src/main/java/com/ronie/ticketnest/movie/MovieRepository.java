package com.ronie.ticketnest.movie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MovieRepository extends JpaRepository<Movies,Long>,JpaSpecificationExecutor<Movies> {
	
}
