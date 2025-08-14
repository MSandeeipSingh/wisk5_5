package com.wisk.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.wisk.dtos.StockRoomEntryDTO;
import com.wisk.dtos.StockRoomFormDTO;
import com.wisk.entities.BrandSize;
import com.wisk.entities.StockRoomInventory;
import com.wisk.repository.BarRepository;
import com.wisk.repository.BrandRepository;
import com.wisk.repository.BrandSizeRepository;
import com.wisk.repository.StockRoomInventoryRepository;
import com.wisk.service.StockRoomInventoryService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/stockroom")
@RequiredArgsConstructor
public class StockRoomController {

    private final BarRepository barRepository;
    private final BrandRepository brandRepository;
    private final BrandSizeRepository sizeRepository;
    private final StockRoomInventoryRepository stockRepo;
    private final StockRoomInventoryService stockRoomInventoryService;

    @GetMapping("/form")
    public String showStockForm(HttpSession session, Model model) {
        Long barId = (Long) session.getAttribute("barId");
        if (barId == null) {
            return "redirect:/login"; // fallback if session expired or no login
        }

        List<BrandSize> brandSizes = sizeRepository.findAll();
        List<StockRoomEntryDTO> list = new ArrayList<>();

        for (BrandSize bs : brandSizes) {
            StockRoomInventory latest = stockRepo.findLatestInventory(barId, bs.getBrand().getId(), bs.getId())
                .stream().findFirst().orElse(null);

            int openingStock = latest != null ? latest.getClosingStock() : 0;

            list.add(new StockRoomEntryDTO(
                barId,
                bs.getBrand().getId(),
                bs.getId(),
                bs.getBrand().getName(),
                bs.getSize(),
                openingStock,
                0, 0, 0
            ));
        }

        StockRoomFormDTO form = new StockRoomFormDTO();
        form.setStocks(list);
        model.addAttribute("form", form);
        return "stockroom-form";
    }


    @PostMapping("/save")
    public String saveStockForm(@ModelAttribute StockRoomFormDTO form, RedirectAttributes redirectAttributes) {
        Long latestStockId = null;

        for (StockRoomEntryDTO dto : form.getStocks()) {
            StockRoomInventory saved = stockRoomInventoryService.saveStockEntry(
                dto.getBarId(),
                dto.getBrandId(),
                dto.getSizeId(),
                dto.getOpeningStock(),
                dto.getReceivedStock(),
                dto.getClosingStock()
            );

            // just store the last saved stockId (or apply logic to pick a specific one)
            latestStockId = saved.getId();
        }

        redirectAttributes.addFlashAttribute("message", "Stock inventory saved successfully!");
        return "redirect:/distribution/form?barId=" + form.getStocks().get(0).getBarId() + "&stockId=" + latestStockId;
    }




}
