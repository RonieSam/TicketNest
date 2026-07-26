package com.ronie.ticketnest.theater;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTheaterDTO(
	@NotBlank(message="Name is required") @Size(min=3,message="Name should contain atleast 3 characters")
	String name,
	@NotBlank
	String city,
	@NotBlank
	String location,
	@NotNull
	int capacity,
	@NotBlank
	String screenType
) {}


//this.name = name;
//this.city = city;
//this.owner = owner;
//this.location = location;
//this.capacity = capacity;
//this.screenType = screenType;