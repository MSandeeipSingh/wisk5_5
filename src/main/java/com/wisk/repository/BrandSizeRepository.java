package com.wisk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.BrandSize;

public interface BrandSizeRepository extends JpaRepository<BrandSize, Long> {
	List<BrandSize> findByBrandId(Long brandId);
}
