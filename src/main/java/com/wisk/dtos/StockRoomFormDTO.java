package com.wisk.dtos;

import java.util.List;

import lombok.Data;

@Data
public class StockRoomFormDTO {
    private List<StockRoomEntryDTO> stocks;
}
