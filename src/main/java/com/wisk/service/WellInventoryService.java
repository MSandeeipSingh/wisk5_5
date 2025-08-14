package com.wisk.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wisk.dtos.WellInventoryDTO;
import com.wisk.entities.Brand;
import com.wisk.entities.BrandSize;
import com.wisk.entities.Well;
import com.wisk.entities.WellInventory;
import com.wisk.repository.BrandSizeRepository;
import com.wisk.repository.DistributionDetailRepository;
import com.wisk.repository.WellInventoryRepository;
import com.wisk.repository.WellRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WellInventoryService {

	private final WellRepository wellRepo;
	private final WellInventoryRepository inventoryRepo;
	private final DistributionDetailRepository distributionDetailRepo;
	private final BrandSizeRepository brandSizeRepository;

	public List<WellInventoryDTO> getLatestTodayInventories(Long wellId) {
		List<WellInventory> entities = inventoryRepo.findLatestInventoryByWellToday(wellId);

		List<WellInventoryDTO> dtoList = new ArrayList<>();
		for (WellInventory inv : entities) {
			WellInventoryDTO dto = new WellInventoryDTO();

			dto.setWellId(wellId);
			dto.setWellName(inv.getWell().getName());
			dto.setBrandId(inv.getBrand().getId());
			dto.setBrandName(inv.getBrand().getName());
			dto.setSizeId(inv.getSize().getId());
			dto.setSizeName(inv.getSize().getSize() + "ml");
			dto.setOpeningStock(inv.getOpeningStock());
			dto.setReceivedStock(inv.getReceivedStock());
			dto.setClosingStock(inv.getClosingStock());
			dto.setDistributionDetailId(
					inv.getDistributionDetail() != null ? inv.getDistributionDetail().getId() : null);
			dto.setStockRoomInventoryId(
					inv.getStockRoomInventory() != null ? inv.getStockRoomInventory().getId() : null);

			dtoList.add(dto);
		}

		return dtoList;
	}
	/*public List<WellInventoryDTO> getLatestTodayInventories(Long wellId) {
	    Long barId = wellRepo.findBarIdByWellId(wellId); // write this repo method

	    List<BrandSize> allBrandSizes = brandSizeRepository.findAll();
	    List<WellInventoryDTO> inventoryDTOList = new ArrayList<>();

	    for (BrandSize bs : allBrandSizes) {
	        // 1. Get previous closing stock (yesterday or last record)
	        Integer opening = inventoryRepo.findLatestClosingStock(barId, wellId, bs.getBrand().getId(), bs.getId())
	                              .orElse(0);

	        // 2. Get received stock today from distribution
	        Integer received = distributionDetailRepo
	                .findDistributedQuantity(barId, wellId, bs.getBrand().getId(), bs.getId(), LocalDate.now())
	                .orElse(0);

	        // 3. Add DTO
	        WellInventoryDTO dto = new WellInventoryDTO();
	        dto.setBarId(barId);
	        dto.setWellId(wellId);
	        dto.setBrandId(bs.getBrand().getId());
	        dto.setBrandName(bs.getBrand().getName());
	        dto.setSizeId(bs.getId());
	        dto.setSizeName(bs.getSize());
	        dto.setOpeningStock(opening);
	        dto.setReceivedStock(received);
	        dto.setClosingStock(0); // to be filled by user
	        dto.setSalestock(0);

	        inventoryDTOList.add(dto);
	    }

	    return inventoryDTOList;
	}*/
	



	public void saveAllInventories(List<WellInventoryDTO> entries) {
		for (WellInventoryDTO dto : entries) {
			Well well = wellRepo.findById(dto.getWellId()).orElseThrow();
			Brand brand = new Brand(dto.getBrandId()); // Optionally fetch from DB if needed
			BrandSize size = new BrandSize(dto.getSizeId()); // Same as above

			WellInventory inv = new WellInventory();
			inv.setWell(well);
			inv.setBrand(brand);
			inv.setSize(size);
			inv.setOpeningStock(dto.getOpeningStock());
			inv.setReceivedStock(dto.getReceivedStock());
			inv.setClosingStock(dto.getClosingStock());
			inv.setSaleStock(dto.getOpeningStock() + dto.getReceivedStock() - dto.getClosingStock());
			inv.setInventoryTimestamp(LocalDateTime.now());

			/*
			 * if (dto.getDistributionDetailId() != null) { inv.setDistributionDetail(new
			 * DistributionDetail(dto.getDistributionDetailId())); }
			 * 
			 * if (dto.getStockRoomInventoryId() != null) { inv.setStockRoomInventory(new
			 * StockRoomInventory(dto.getStockRoomInventoryId())); }
			 */

			inventoryRepo.save(inv);
		}
	}

	// Define your well flow manually or dynamically
	public Long getNextWellId(Long currentWellId) {
		if (currentWellId == 1L)
			return 2L;
		if (currentWellId == 2L)
			return null;
		return null;
	}
}
