package com.ronie.ticketnest.booking;

import java.time.LocalDateTime;
import java.util.List;

import com.ronie.ticketnest.movie.MovieResponse;
import com.ronie.ticketnest.movieshow.MovieShowResponse;
import com.ronie.ticketnest.theatre.TheatreResponse;

public record BookingResponse(
        Long id,
        BookingStatus status,
        MovieResponse movie,
        TheatreResponse theatre,
        MovieShowResponse show,
        List<String> seats,
        double amount,
        LocalDateTime bookedAt
) {}
