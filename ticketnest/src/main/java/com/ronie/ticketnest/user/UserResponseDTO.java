package com.ronie.ticketnest.user;

public record UserResponseDTO(
	
		String email,
		String name,
		UserRoles role
){}
