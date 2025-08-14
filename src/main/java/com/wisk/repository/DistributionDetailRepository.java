package com.wisk.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wisk.entities.DistributionDetail;

public interface DistributionDetailRepository extends JpaRepository<DistributionDetail, Long> {
	
	
	Optional<DistributionDetail> findDistributionDetailById(Long id);
	@Query("""
		    SELECT d FROM DistributionDetail d
		    WHERE d.well.id = :wellId
		    AND d.distribution.distributionTimestamp BETWEEN :start AND :end
		""")
		List<DistributionDetail> findTodayDistributionsByWell(
		    @Param("wellId") Long wellId,
		    @Param("start") LocalDateTime start,
		    @Param("end") LocalDateTime end
		);
	
	@Query("""
		    SELECT dd.quantity
		    FROM DistributionDetail dd
		    JOIN dd.distribution d
		    WHERE dd.well.id = :wellId
		      AND d.brand.id = :brandId
		      AND d.size.id = :sizeId
		      AND d.bar.id = :barId
		      AND DATE(d.distributionTimestamp) = :date
		""")
		Optional<Integer> findDistributedQuantity(Long barId, Long wellId, Long brandId, Long sizeId, LocalDate date);


}

