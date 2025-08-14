package com.wisk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.Bar;
import com.wisk.entities.BarPrice;
import com.wisk.entities.BrandSize;

public interface BarPriceRepository extends JpaRepository<BarPrice, Long> {
	 List<BarPrice> findByBarId(Long barId);
	    Optional<BarPrice> findByBarIdAndBrandSizeId(Long barId, Long brandSizeId);
	    Optional<BarPrice> findByBarAndBrandSize(Bar bar, BrandSize brandSize);
	    List<BarPrice> findByBar(Bar bar);

}
