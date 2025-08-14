package com.wisk.dtos;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DistributionFormWrapper {
    private List<DistributionRequestDTO> distributionForms;
}