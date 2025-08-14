package com.wisk.dtos;

import lombok.Data;

@Data
public class DistributedWellInfoDTO {
    private Long wellId;
    private String wellName;
    private int quantity;
}

