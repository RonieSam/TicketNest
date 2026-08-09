package com.ronie.ticketnest.redis;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.movieshow.MovieShowSeatStatus;

@Service
public class RedisService {
	private final RedisTemplate<String,String> redisTemplate;
	
	public RedisService(RedisTemplate<String,String> redisTemplate) {
		this.redisTemplate=redisTemplate;
	}
	
	public boolean lockSeat(Long seatId, Long movieShowId, Long userId) {

	    return Boolean.TRUE.equals(
	        redisTemplate.opsForValue().setIfAbsent(
	            "seat_id_" + seatId + "-show_id_" + movieShowId,
	            userId.toString(),
	            Duration.ofMinutes(5)
	        )
	    );
	}
	
	public MovieShowSeatStatus getStatus(Long seatId,Long movieShowId) {
		String user= redisTemplate.opsForValue().get("seat_id_"+seatId+"-show_id_"+movieShowId);
		if(user!=null)return MovieShowSeatStatus.LOCKED;
		else return MovieShowSeatStatus.AVAILABLE;
	}
	
	public void deleteLock(Long seatId,Long movieShowId) {
		redisTemplate.delete("seat_id_"+seatId+"-show_id_"+movieShowId);
	}
	
	public boolean isLockedUser(Long seatId,Long movieShowId,Long userId) {
		String user=redisTemplate.opsForValue().get("seat_id_"+seatId+"-show_id_"+movieShowId);
		return userId.toString().equals(user);
	}
	
	
	public Long getLockExpiration(Long seatId,Long movieShowId) {
		return redisTemplate.getExpire("seat_id_"+seatId+"-show_id_"+movieShowId,TimeUnit.SECONDS);
	}
}
