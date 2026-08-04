package com.ronie.ticketnest.movie;


public class MovieMapper {
	public static MovieResponse toResponse(Movies movie) {
		return new MovieResponse(
				movie.getId(),
				movie.getTitle(),
				movie.getLanguage(),
				movie.getGenre(),
				movie.getDuration(),
				movie.getPosterUrl(),
				movie.getCertificate());
	}
}
//Long id,
//@NotEmpty
//String title,
//@NotEmpty
//String language,
//@NotEmpty
//String genre,
//@NotNull
//Duration duration,
//@NotEmpty
//String posterUrl
//) {