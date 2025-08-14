package com.wisk.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.wisk.entities.Bar;
import com.wisk.entities.Brand;
import com.wisk.entities.BrandSize;
import com.wisk.entities.StockRoomInventory;
import com.wisk.repository.BarRepository;
import com.wisk.repository.BrandRepository;
import com.wisk.repository.BrandSizeRepository;
import com.wisk.repository.StockRoomInventoryRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StockRoomInventoryService {

    private final BarRepository barRepository;
    private final BrandRepository brandRepository;
    private final BrandSizeRepository brandSizeRepository;
    private final StockRoomInventoryRepository stockRoomInventoryRepository;

    public StockRoomInventory saveStockEntry(Long barId, Long brandId, Long sizeId, int openingStock, int receivedStock, int closingStock) {

        Bar bar = barRepository.findById(barId).orElseThrow(() -> new RuntimeException("Bar not found"));
        Brand brand = brandRepository.findById(brandId).orElseThrow(() -> new RuntimeException("Brand not found"));
        BrandSize size = brandSizeRepository.findById(sizeId).orElseThrow(() -> new RuntimeException("Size not found"));

        StockRoomInventory stock = new StockRoomInventory();
        stock.setBar(bar);
        stock.setBrand(brand);
        stock.setSize(size);
        stock.setOpeningStock(openingStock);
        stock.setReceivedStock(receivedStock);
        stock.setClosingStock(closingStock);
        stock.setSaleStock(openingStock + receivedStock - closingStock);
        stock.setInventoryTimestamp(LocalDateTime.now());

        return stockRoomInventoryRepository.save(stock); // 🔁 return saved entity
    }

}
