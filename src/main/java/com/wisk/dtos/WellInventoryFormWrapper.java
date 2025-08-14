package com.wisk.dtos;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class WellInventoryFormWrapper {
    private List<WellInventoryDTO> entries = new ArrayList<>();
}