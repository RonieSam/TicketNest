package com.ronie.ticketnest.user;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<Users, Long>{
	public Users findByEmail(String email);
	public boolean existsByEmail(String email);

}
