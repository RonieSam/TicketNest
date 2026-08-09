package com.ronie.ticketnest.user;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


@Entity
public class Users {
	@Id @GeneratedValue
	private Long id;
	@NotBlank(message="Email cannot be empty or blank.") @Email(message="Email is not valid.")
	private String email;
	@NotBlank @Size(min=2,message="Name must be atleast 2 characters long.")
	private String name;
	@NotNull
	private String passwordHash;
	private UserRoles role;
	private LocalDateTime createdAt;
	private boolean isEmailVerified;
	public Users(
			@NotBlank(message = "Email cannot be empty or blank.") @Email(message = "Email is not valid.") String email,
			@NotBlank @Size(min = 2, message = "Name must be atleast 2 characters long.") String name,
			@NotNull String passwordHash, UserRoles role) {
		super();
		this.email = email;
		this.name = name;
		this.passwordHash = passwordHash;
		this.role = role;
		this.isEmailVerified=false;
	}
	
	public Users() {}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}
	public String getPasswordHash() {
		return passwordHash;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Long getId() {
		return id;
	}
	public UserRoles getRole() {
		return role;
	}
	
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	@PrePersist
	public void setUserCreationTime() {
		this.createdAt=LocalDateTime.now();
	}

	public boolean isEmailVerified() {
		return isEmailVerified;
	}

	public void setEmailVerified(boolean isEmailVerified) {
		this.isEmailVerified = isEmailVerified;
	}
	
}
