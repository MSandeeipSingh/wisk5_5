package com.wisk.dtos;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import lombok.Data;
@Data
public class DistributionRequestDTO {

    private Long barId;
    private Long stockRoomInventoryId;
    
    private Long brandId;        // ✅ required
    private Long brandSizeId;    // ✅ required
    
    private String brandName;
    private Long sizeId;
    private String sizeName;
    private int saleStock;
    private List<WellDistributionDTO> wellQuantities = new ArrayList<>();
    
	private LocalDateTime inventoryTimestamp;
	private LocalDateTime distributionTimestamp;

    

      
}

