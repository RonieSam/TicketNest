package com.ronie.ticketnest.security;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.http.ResponseCookie;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.exception.InvalidTokenException;
import com.ronie.ticketnest.exception.TokenExpiredException;
import com.ronie.ticketnest.user.Users;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;

@Service
public class JwtService {
	private String str="Thisisaticketbookingsystemusingspringbootandreact";
	private SecretKey secretKey;
	

	
	@PostConstruct
	void init() {
		secretKey=Keys.hmacShaKeyFor(str.getBytes());
	}
	
	public String generateAccessToken(Users user) {
		return Jwts.builder()
	    .subject(user.getEmail())
	    .claim("role", user.getRole().name())
	    .issuedAt(new Date())
	    .expiration(new Date(System.currentTimeMillis()+60*60*1000))
	    .signWith(secretKey)
	    .compact();
		
	}
	
	public String generateRefreshToken(Users user) {
		return Jwts.builder()
	    .subject(user.getEmail())
	    .claim("role", user.getRole().name())
	    .issuedAt(new Date())
	    .expiration(new Date(System.currentTimeMillis()+60*60*1000*24*7))
	    .signWith(secretKey)
	    .compact();
		
	}
	
	public String generateAccessCookie(String accessToken) {
		ResponseCookie accessCookie=ResponseCookie.from("AccessToken",accessToken)
				.httpOnly(true)
		        .secure(false)        // true in production
		        .path("/")
		        .sameSite("Lax")
		        .maxAge(60 * 60)
		        .build();
		return accessCookie.toString();
	}
	
	public String generateRefreshCookie(String refreshToken) {
		ResponseCookie refreshCookie=ResponseCookie.from("RefreshToken",refreshToken)
				   .httpOnly(true)
			       .secure(false)
			       .path("/auth/refresh")
			       .sameSite("Lax")
			       .maxAge(7 * 24 * 60 * 60)
			       .build();
		return refreshCookie.toString();
	}
	
	
	
	
	public boolean validateToken(String email,UserDetails userDetails) {
		
		if(email.equals(userDetails.getUsername())) {
			return true;
		}
		return false;
	}
	
	public String extractUserEmail(String token) {
		try {
			return Jwts.parser()
					.verifyWith(secretKey)
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getSubject();
		} catch (ExpiredJwtException e) {
			throw new TokenExpiredException("Token has expired.");
		} catch (JwtException | IllegalArgumentException e) {
			throw new InvalidTokenException("Token is invalid.");
		}
	}
	
	public boolean  isTokenExpired(String token) {
		try {
			Date expiration = Jwts.parser()
					.verifyWith(secretKey)
					.build()
					.parseSignedClaims(token)
					.getPayload()
					.getExpiration();
			return new Date().after(expiration);
		} catch (ExpiredJwtException e) {
			return true;
		} catch (JwtException | IllegalArgumentException e) {
			throw new InvalidTokenException("Token is invalid.");
		}
	}
}
