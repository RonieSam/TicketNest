package com.ronie.ticketnest.movieshow;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ronie.ticketnest.redis.RedisService;

@Service
public class MovieShowSeatService {
	
	private final MovieShowSeatsRepository seatRepository;
	private final RedisService redisService;
	
	MovieShowSeatService(MovieShowSeatsRepository seatRepository,RedisService redisService){
		this.seatRepository=seatRepository;
		this.redisService=redisService;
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
	
	public List<MovieShowSeatResponse> getSeats(Long movieShowId){
		
		List<MovieShowSeats> seats=seatRepository.findAllByMovieShowId(movieShowId);
		 return seats.stream().map((seat)->{
			 MovieShowSeatStatus status=redisService.getStatus(seat.getId(), seat.getMovieShow().getId());
			 Long lockExpiresIn=null;
			 if(status==MovieShowSeatStatus.LOCKED) lockExpiresIn=redisService.getLockExpiration(seat.getId(), seat.getMovieShow().getId());
			 return MovieShowMapper.toResponse(seat, status, lockExpiresIn);
		 }).toList();
	}
	
	
}
