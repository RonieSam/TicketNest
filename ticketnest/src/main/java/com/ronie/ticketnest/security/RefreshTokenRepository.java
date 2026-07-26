package com.ronie.ticketnest.security;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import com.ronie.ticketnest.user.Users;

import jakarta.transaction.Transactional;

public interface RefreshTokenRepository extends JpaRepository<RefreshTokens,Long>{
	Optional<RefreshTokens> findByRefreshToken(String refreshToken);
	
	@Modifying
	@Transactional
	void deleteByUser(Users user);
	void deleteByRefreshToken(String refreshToken);
}
