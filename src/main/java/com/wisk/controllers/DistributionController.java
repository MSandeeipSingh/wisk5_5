package com.wisk.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wisk.dtos.DistributionFormWrapper;
import com.wisk.dtos.DistributionRequestDTO;
import com.wisk.dtos.WellDistributionDTO;
import com.wisk.entities.StockRoomInventory;
import com.wisk.repository.BarRepository;
import com.wisk.repository.BrandRepository;
import com.wisk.repository.BrandSizeRepository;
import com.wisk.repository.StockRoomInventoryRepository;
import com.wisk.repository.WellRepository;
import com.wisk.service.DistributionService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/distribution")
@RequiredArgsConstructor
public class DistributionController {

	private final DistributionService distributionService;
	private final BarRepository barRepository;
	private final BrandRepository brandRepository;
	private final BrandSizeRepository brandSizeRepository;
	private final WellRepository wellRepository;
	private final StockRoomInventoryRepository stockRepo;

	/*@GetMapping("/form")
	public String showDistributionForm(@RequestParam Long barId, Model model) {

	    List<StockRoomInventory> stockList = stockRepo.findDistributableStock(barId);

	    if (stockList.isEmpty()) {
	        model.addAttribute("message", "No stock available for distribution.");
	        return "distribution-form";
	    }

	    List<DistributionRequestDTO> distributionForms = new ArrayList<>();

	    for (StockRoomInventory stock : stockList) {
	        DistributionRequestDTO form = new DistributionRequestDTO();
	        form.setBarId(barId);
	        form.setStockRoomInventoryId(stock.getId());
	        form.setBrandId(stock.getBrand().getId());
	        form.setBrandSizeId(stock.getSize().getId());
	        form.setBrandName(stock.getBrand().getName());
	        form.setSizeName(stock.getSize().getSize() + "ml"); // or any custom formatting
	        

	        List<WellDistributionDTO> wells = new ArrayList<>();
	        wells.add(new WellDistributionDTO(1L, 0)); // Well-1
	        wells.add(new WellDistributionDTO(2L, 0)); // Well-2
	        form.setWellQuantities(wells);

	        distributionForms.add(form);
	    }
	    DistributionFormWrapper formWrapper = new DistributionFormWrapper();
	    formWrapper.setDistributionForms(distributionForms);
	    model.addAttribute("formWrapper", formWrapper);
	    //model.addAttribute("distributionForms", distributionForms);
	    model.addAttribute("barId", barId);
	    return "distribution-form";
	}*/
	@GetMapping("/form")
	public String showDistributionForm(@RequestParam Long barId, Model model) {

	    List<StockRoomInventory> stockList = stockRepo.findLatestStockByBar(barId);

	    if (stockList.isEmpty()) {
	        model.addAttribute("message", "No stock available for distribution.");
	        return "distribution-form";
	    }

	    List<DistributionRequestDTO> distributionForms = new ArrayList<>();

	    for (StockRoomInventory stock : stockList) {
	        DistributionRequestDTO form = new DistributionRequestDTO();
	        form.setBarId(barId);
	        form.setStockRoomInventoryId(stock.getId());
	        form.setBrandId(stock.getBrand().getId());
	        form.setBrandName(stock.getBrand().getName());
	        form.setBrandSizeId(stock.getSize().getId());
	        form.setSizeName(stock.getSize().getSize() + "ml");

	        // ✅ Ensure sale stock is calculated
	        int saleStock = stock.getOpeningStock() + stock.getReceivedStock() - stock.getClosingStock();
	        form.setSaleStock(saleStock);

	        // Add wells
	        List<WellDistributionDTO> wells = new ArrayList<>();
	        wells.add(new WellDistributionDTO(1L, 0)); // Well-1
	        wells.add(new WellDistributionDTO(2L, 0)); // Well-2
	        form.setWellQuantities(wells);

	        distributionForms.add(form);
	    }

	    DistributionFormWrapper formWrapper = new DistributionFormWrapper();
	    formWrapper.setDistributionForms(distributionForms);

	    model.addAttribute("formWrapper", formWrapper);
	    return "distribution-form";
	}

	@PostMapping("/submit-all")
	public String submitAllDistributions(@ModelAttribute DistributionFormWrapper formWrapper,
	                                     RedirectAttributes redirectAttributes) {
	    for (DistributionRequestDTO dto : formWrapper.getDistributionForms()) {
	        distributionService.distributeStock(dto);
	    }

	    redirectAttributes.addFlashAttribute("message", "All distributions saved.");
	    return "redirect:/well-inventory/entry/1";
	}


}
