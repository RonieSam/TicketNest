package com.ronie.ticketnest.theatre;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TheatreResponse(
		Long id,
		@NotBlank(message="Name is required") @Size(min=3,message="Name should contain atleast 3 characters")
		String name,
		@NotEmpty
		Long ownerId,
		@NotBlank
		String city,
		@NotBlank
		String location,
		@NotNull
		int capacity,
		@NotBlank
		String screenType,
		int rows,
		int seatsPerRow
) {}
