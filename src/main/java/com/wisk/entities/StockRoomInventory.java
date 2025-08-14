package com.wisk.entities;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
@Entity
@Table(name="wisk5-5_StockRoomInv")
public class StockRoomInventory {
    @Id @GeneratedValue
    private Long id;

    @ManyToOne
    @JoinColumn(name = "bar_id")
    private Bar bar;

    @ManyToOne
    private Brand brand;

    @ManyToOne
    private BrandSize size;

    private int openingStock;
    private int receivedStock;
    private int closingStock;
    private int saleStock;  // calculated: opening + received - closing
    
	private LocalDateTime inventoryTimestamp;

    @OneToMany(mappedBy = "stockRoomInventory", cascade = CascadeType.ALL)
    private List<Distribution> distributions;
}

