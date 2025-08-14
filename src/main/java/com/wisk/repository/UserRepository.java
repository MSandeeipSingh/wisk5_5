package com.wisk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.UserMgm;

public interface UserRepository extends JpaRepository<UserMgm, Long> {
	
	 UserMgm findByUsernameAndPassword(String username, String password);

}
