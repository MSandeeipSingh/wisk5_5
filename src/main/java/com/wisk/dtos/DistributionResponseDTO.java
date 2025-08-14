package com.wisk.dtos;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class DistributionResponseDTO {
    private Long distributionId;
    private Long barId;
    private Long brandId;
    private Long brandSizeId;
    private LocalDateTime distributionTimestamp;

    private List<DistributedWellInfoDTO> distributedWells;
}
