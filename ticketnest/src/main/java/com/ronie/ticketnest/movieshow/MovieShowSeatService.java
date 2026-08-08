package com.ronie.ticketnest.movieshow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MovieShowSeatService {
	
	private final MovieShowSeatsRepository seatRepository;
	
	MovieShowSeatService(MovieShowSeatsRepository seatRepository){
		this.seatRepository=seatRepository;
	}
	
	public List<MovieShowSeats> createSeatLayout(int rows,int seatsPerRows,MovieShows movieShow){
		List<MovieShowSeats> seats=new ArrayList<>();
		for(int r=1;r<=rows;r++) {
			char rowLabel=(char)('A'+r-1);
			for(int  c=1;c<=seatsPerRows;c++) {
				String label=rowLabel+String.valueOf(c);
				MovieShowSeats seat=new MovieShowSeats(r,c,label,movieShow);
				seats.add(seat);
			}
		}
		seatRepository.saveAll(seats);
		return seats;
	}
	
	
}
