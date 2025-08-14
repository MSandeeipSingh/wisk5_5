package com.wisk.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wisk.entities.Distribution;

public interface DistributionRepository extends JpaRepository<Distribution, Long> {}
