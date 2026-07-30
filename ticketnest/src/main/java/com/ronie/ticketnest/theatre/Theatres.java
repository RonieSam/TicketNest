package com.ronie.ticketnest.theatre;

import java.time.LocalDateTime;

import com.ronie.ticketnest.user.Users;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


@Entity
public class Theatres {
	@GeneratedValue @Id
	private Long id;
	@NotEmpty @Size(min=3,max=20)
	private String name;
	@NotEmpty @Size(min=3,max=15)
	private String city;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "owner_id", nullable = false)
	private Users owner;
	
	@NotEmpty
	private String location;
	private int capacity;
	private  int rows;
	private int seatsPerRow;
	private String screenType;
	LocalDateTime registeredAt;
	public Theatres(@NotEmpty @Size(min = 3, max = 20) String name, @NotEmpty @Size(min = 3, max = 15) String city,
			Users owner, @NotEmpty String location, int capacity, String screenType,int seatsPerRow,int rows) {
		super();
		this.name = name;
		this.city = city;
		this.owner = owner;
		this.location = location;
		this.capacity = capacity;
		this.screenType = screenType;
		this.rows=rows;
		this.seatsPerRow=seatsPerRow;
	}
	
	public Theatres() {}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Users getOwner() {
		return owner;
	}
	public void setOwner(Users owner) {
		this.owner = owner;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public int getCapacity() {
		return capacity;
	}
	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}
	
	public int getRows() {
		return rows;
	}
	public void setRows(int rows) {
		this.rows = rows;
	}
	public int getSeatsPerRow() {
		return seatsPerRow;
	}
	public void setSeatsPerRow(int seatsPerRow) {
		this.seatsPerRow = seatsPerRow;
	}
	public String getScreenType() {
		return screenType;
	}
	public void setScreenType(String screenType) {
		this.screenType = screenType;
	}
	public Long getId() {
		return id;
	}
	public LocalDateTime getRegisteredAt() {
		return registeredAt;
	}
	
	
	
}
