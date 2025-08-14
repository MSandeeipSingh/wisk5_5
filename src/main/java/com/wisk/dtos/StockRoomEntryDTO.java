package com.wisk.dtos;

import com.wisk.entities.Bar;
import com.wisk.entities.Brand;
import com.wisk.entities.BrandSize;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockRoomEntryDTO {

	 
	    private Long barId;
	    private Long brandId;
	    private Long sizeId;
	    private String brandName;   // for display
	    private String sizeName;    // for display
	    private int openingStock;
	    private int receivedStock;
	    private int closingStock;
	    private int saleStock;
	}

