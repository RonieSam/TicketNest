package com.ronie.ticketnest.movie;

import java.math.BigDecimal;

public record MovieSearchRequest (
		 String title,
		 String genre,
		 String language
		){
	
}
