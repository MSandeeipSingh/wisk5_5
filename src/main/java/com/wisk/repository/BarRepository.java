package com.wisk.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.Bar;

public interface BarRepository extends JpaRepository<Bar, Long> {
	Optional<Bar> findByBarName(String barName);

}
