package com.wisk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wisk.entities.Well;

public interface WellRepository extends JpaRepository<Well, Long> {
	List<Well> findByBarId(Long barId);
	
	@Query("SELECT w.bar.id FROM Well w WHERE w.id = :wellId")
	Long findBarIdByWellId(@Param("wellId") Long wellId);



}
