package com.wisk.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.wisk.entities.DistributionDetail;
import com.wisk.entities.StockRoomInventory;
import com.wisk.entities.WellInventory;

public interface WellInventoryRepository extends JpaRepository<WellInventory, Long> {
	
	@Query("""
		    SELECT w FROM WellInventory w 
		    WHERE w.well.id = :wellId AND w.brand.id = :brandId AND w.size.id = :sizeId 
		    ORDER BY w.inventoryTimestamp DESC
		""")
		List<WellInventory> findLatestByWellAndBrandAndSize(
		    @Param("wellId") Long wellId,
		    @Param("brandId") Long brandId,
		    @Param("sizeId") Long sizeId
		);


    @Query("SELECT w FROM WellInventory w WHERE w.well.id = :wellId ORDER BY w.inventoryTimestamp DESC")
    List<WellInventory> findLatestByWell(@Param("wellId") Long wellId);

    @Query("SELECT SUM(w.receivedStock) FROM WellInventory w WHERE w.well.id = :wellId AND DATE(w.inventoryTimestamp) = CURRENT_DATE")
    Integer findReceivedToday(@Param("wellId") Long wellId);
    @Query("""
    	    SELECT w FROM WellInventory w
    	    WHERE w.well.id = :wellId AND w.inventoryTimestamp IN (
    	        SELECT MAX(w2.inventoryTimestamp) FROM WellInventory w2
    	        WHERE w2.well.id = :wellId
    	        GROUP BY w2.brand.id, w2.size.id
    	    )
    	    ORDER BY w.inventoryTimestamp DESC
    	""")
    	List<WellInventory> findLatestInventoriesPerBrandSize(@Param("wellId") Long wellId);
    Optional<DistributionDetail> findDistributionDetailById(Long id);
    Optional<StockRoomInventory> findStockRoomInventoryById(Long id);
    @Query("""
    	    SELECT w FROM WellInventory w
    	    WHERE w.well.id = :wellId
    	      AND DATE(w.inventoryTimestamp) = CURRENT_DATE
    	      AND w.inventoryTimestamp = (
    	          SELECT MAX(w2.inventoryTimestamp)
    	          FROM WellInventory w2
    	          WHERE DATE(w2.inventoryTimestamp) = CURRENT_DATE
    	      )
    	    ORDER BY w.brand.id, w.size.id
    	""")
    	List<WellInventory> findLatestInventoriesOfToday(@Param("wellId") Long wellId);
    
   /* @Query(value = """
    	    SELECT * 
    	    FROM `wisk5-5_well_inventory`
    	    WHERE well_id = :wellId
    	      AND DATE(inventory_timestamp) = CURDATE()
    	      AND DATE_FORMAT(inventory_timestamp, '%Y-%m-%d %H:%i') = (
    	          SELECT DATE_FORMAT(MAX(inventory_timestamp), '%Y-%m-%d %H:%i')
    	          FROM `wisk5-5_well_inventory`
    	          WHERE DATE(inventory_timestamp) = CURDATE()
    	      )
    	    """, nativeQuery = true)
    	List<WellInventory> findLatestInventoryByWellToday(@Param("wellId") Long wellId);*/
    @Query(value = """
    	    SELECT * 
    	    FROM `wisk5-5_well_inventory`
    	    WHERE well_id = :wellId
    	      AND DATE(inventory_timestamp) = CURDATE()
    	      AND DATE_FORMAT(inventory_timestamp, '%Y-%m-%d %H:%i') = (
    	          SELECT DATE_FORMAT(MAX(inventory_timestamp), '%Y-%m-%d %H:%i')
    	          FROM `wisk5-5_well_inventory`
    	          WHERE DATE(inventory_timestamp) = CURDATE()
    	            AND well_id = :wellId
    	      )
    	    """, nativeQuery = true)
    	List<WellInventory> findLatestInventoryByWellToday(@Param("wellId") Long wellId);

   
    
    @Query("SELECT wi FROM WellInventory wi WHERE wi.well.id = :wellId AND wi.brand.id = :brandId AND wi.size.id = :sizeId ORDER BY wi.inventoryTimestamp DESC")
    List<WellInventory> findLatestClosingStock(Long wellId, Long brandId, Long sizeId);


    
    

   

}

