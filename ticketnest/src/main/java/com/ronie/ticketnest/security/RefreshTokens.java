package com.ronie.ticketnest.security;

import com.ronie.ticketnest.user.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class RefreshTokens {
	@GeneratedValue @Id
	Long id;
	@NotEmpty 
	String refreshToken;
	
	@NotNull @OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	Users user;

	public RefreshTokens(@NotEmpty String refreshToken, @NotNull Users user) {
		super();
		this.refreshToken = refreshToken;
		this.user = user;
	}
	
	public RefreshTokens() {}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public Users getUser() {
		return user;
	}
	
	
	
}
