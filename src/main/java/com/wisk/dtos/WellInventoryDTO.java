package com.wisk.dtos;

import lombok.Data;

@Data
public class WellInventoryDTO {
	private Long barId;

    private Long brandId;
    private String brandName;

    private Long sizeId;
    private String sizeName;

    private Long stockRoomInventoryId;
    private Long distributionDetailId;

    private Long wellId;
    private String wellName;

    private int openingStock;
    private int receivedStock;
    private int closingStock;
    private int salestock;
}
