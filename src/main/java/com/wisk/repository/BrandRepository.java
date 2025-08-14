package com.wisk.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {
	Optional<Brand> findByName(String name);
}
