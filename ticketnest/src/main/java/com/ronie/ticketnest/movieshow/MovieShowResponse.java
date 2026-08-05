package com.ronie.ticketnest.movieshow;

import java.time.LocalDateTime;

public record MovieShowResponse(Long id,Long theatreId,Long movieId,double price,LocalDateTime startTime,LocalDateTime endTime) {
	
}
//this.theatre = theatre;
//this.movie = movie;
//this.price = price;
//this.startTime = startTime;
//this.endTime = endTime;