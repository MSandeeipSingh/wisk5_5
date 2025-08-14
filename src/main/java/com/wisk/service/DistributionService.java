package com.wisk.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.wisk.dtos.DistributionRequestDTO;
import com.wisk.dtos.WellDistributionDTO;
import com.wisk.entities.Bar;
import com.wisk.entities.Brand;
import com.wisk.entities.BrandSize;
import com.wisk.entities.Distribution;
import com.wisk.entities.DistributionDetail;
import com.wisk.entities.StockRoomInventory;
import com.wisk.entities.Well;
import com.wisk.entities.WellInventory;
import com.wisk.repository.BarRepository;
import com.wisk.repository.BrandRepository;
import com.wisk.repository.BrandSizeRepository;
import com.wisk.repository.DistributionRepository;
import com.wisk.repository.StockRoomInventoryRepository;
import com.wisk.repository.WellInventoryRepository;
import com.wisk.repository.WellRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DistributionService {

	private final BarRepository barRepository;
	private final BrandRepository brandRepository;
	private final BrandSizeRepository brandSizeRepository;
	private final WellRepository wellRepository;
	private final StockRoomInventoryRepository stockRepo;
	private final DistributionRepository distributionRepository;
	private final WellInventoryRepository wellInventoryRepository;

	public void distributeStock(DistributionRequestDTO dto) {
		if (dto.getBarId() == null || dto.getBrandId() == null || dto.getBrandSizeId() == null) {
			throw new IllegalArgumentException("Bar, Brand, and Size must not be null");
		}

		// 🔍 Fetch references
		Bar bar = barRepository.findById(dto.getBarId()).orElseThrow(() -> new RuntimeException("Bar not found"));

		Brand brand = brandRepository.findById(dto.getBrandId())
				.orElseThrow(() -> new RuntimeException("Brand not found"));

		BrandSize size = brandSizeRepository.findById(dto.getBrandSizeId())
				.orElseThrow(() -> new RuntimeException("Brand size not found"));

		// 📦 Get latest stock record for this combination
		StockRoomInventory latestStock = stockRepo.findLatestInventory(bar.getId(), brand.getId(), size.getId())
				.stream().findFirst().orElseThrow(() -> new RuntimeException("No stock found for selected Brand/Size"));

		// 🧾 Create parent distribution
		Distribution distribution = new Distribution();
		distribution.setBar(bar);
		distribution.setBrand(brand);
		distribution.setSize(size);
		distribution.setStockRoomInventory(latestStock);
		distribution.setDistributionTimestamp(LocalDateTime.now());
		distribution.setInventoryTimestamp(LocalDateTime.now());

		List<DistributionDetail> distributionDetails = new ArrayList<>();

		// ➕ Add each Well quantity (if > 0)
		for (WellDistributionDTO wellDto : dto.getWellQuantities()) {
			if (wellDto.getQuantity() <= 0)
				continue;

			Well well = wellRepository.findById(wellDto.getWellId())
					.orElseThrow(() -> new RuntimeException("Well not found: ID = " + wellDto.getWellId()));

			DistributionDetail detail = new DistributionDetail();
			detail.setDistribution(distribution);
			detail.setWell(well);
			detail.setQuantity(wellDto.getQuantity());

			distributionDetails.add(detail);
		}

		// 🧾 Link and save the distribution
		distribution.setDistributionDetails(distributionDetails);
		distributionRepository.save(distribution); // will cascade save details

		// 📊 For each detail, create WellInventory
		for (DistributionDetail detail : distributionDetails) {
			Well well = detail.getWell();

			int lastClosing = wellInventoryRepository
					.findLatestByWellAndBrandAndSize(well.getId(), brand.getId(), size.getId()).stream().findFirst()
					.map(WellInventory::getClosingStock).orElse(0);

			WellInventory inv = new WellInventory();
			inv.setWell(well);
			inv.setBrand(brand);
			inv.setSize(size);
			inv.setOpeningStock(lastClosing);
			inv.setReceivedStock(detail.getQuantity());
			inv.setClosingStock(0); // Set during well consumption later
			inv.setSaleStock(0); // Calculated later
			inv.setInventoryTimestamp(LocalDateTime.now());
			inv.setDistributionDetail(detail);
			inv.setStockRoomInventory(latestStock);

			wellInventoryRepository.save(inv);
		}
	}

}
