package com.ronie.ticketnest.movieshow;

import java.time.LocalDateTime;

public record MovieShowSearchRequest(
			Long theatreId,
			Long movieId,
			Double minPrice,
			Double maxPrice,
			LocalDateTime afterTime,
			LocalDateTime beforeTime
		) {
	
}
