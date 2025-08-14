package com.wisk.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name="wisk5-5_WellInventory")
public class WellInventory {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "well_id")
    private Well well;


    @ManyToOne
    private Brand brand;

    @ManyToOne
    private BrandSize size;

    private int openingStock;
    private int receivedStock;
    private int closingStock;
    private int saleStock;

    private LocalDateTime inventoryDate;
    private LocalDateTime inventoryTimestamp; 


    // Optional tracking (strongly recommended)
    @ManyToOne
    @JoinColumn(name = "distribution_detail_id")
    private DistributionDetail distributionDetail;


    @ManyToOne
    private StockRoomInventory stockRoomInventory;
}

