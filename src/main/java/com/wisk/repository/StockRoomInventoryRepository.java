package com.wisk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wisk.entities.StockRoomInventory;

public interface StockRoomInventoryRepository extends JpaRepository<StockRoomInventory, Long> {

	// @Query("SELECT s FROM StockRoomInventory s WHERE s.bar.id = :barId AND
	// s.brand.id = :brandId AND s.size.id = :sizeId ORDER BY s.inventoryTimestamp
	// DESC")
	// List<StockRoomInventory> findLatestInventory(@Param("barId") Long barId,
	// @Param("brandId") Long brandId, @Param("sizeId") Long sizeId);
	List<StockRoomInventory> findByBarIdAndSaleStockGreaterThan(Long barId, int saleStock);

	@Query("SELECT s FROM StockRoomInventory s WHERE s.bar.id = :barId AND s.brand.id = :brandId AND s.size.id = :sizeId ORDER BY s.inventoryTimestamp DESC")
	List<StockRoomInventory> findLatestInventory(Long barId, Long brandId, Long sizeId);

	@Query("SELECT s FROM StockRoomInventory s " + "WHERE s.bar.id = :barId " + "AND s.saleStock > 0 "
			+ "ORDER BY s.inventoryTimestamp DESC")
	List<StockRoomInventory> findDistributableStock(Long barId);

	@Query("""
			    SELECT s FROM StockRoomInventory s
			    WHERE s.bar.id = :barId
			    AND s.inventoryTimestamp IN (
			        SELECT MAX(s2.inventoryTimestamp) FROM StockRoomInventory s2
			        WHERE s2.bar.id = :barId
			        GROUP BY s2.brand.id, s2.size.id
			    )
			""")
	List<StockRoomInventory> findLatestStockPerBrandSize(@Param("barId") Long barId);

	@Query("""
			    SELECT s FROM StockRoomInventory s
			    WHERE s.inventoryTimestamp IN (
			        SELECT MAX(s2.inventoryTimestamp)
			        FROM StockRoomInventory s2
			        WHERE s2.bar.id = :barId
			        GROUP BY s2.brand.id, s2.size.id
			    ) AND s.bar.id = :barId
			""")
	List<StockRoomInventory> findLatestStockByBar(@Param("barId") Long barId);

	Optional<StockRoomInventory> findStockRoomInventoryById(Long id);
}
