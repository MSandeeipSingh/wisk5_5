package com.wisk.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.wisk.dtos.WellInventoryDTO;
import com.wisk.dtos.WellInventoryFormWrapper;
import com.wisk.service.WellInventoryService;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/well-inventory")
@RequiredArgsConstructor
public class WellInventoryController {

	private final WellInventoryService wellInventoryService;

	@GetMapping("/entry/{wellId}")
	public String showWellInventoryForm(@PathVariable Long wellId, Model model, HttpSession session) {
		Long barId = (Long) session.getAttribute("barId");
		if (barId == null)
			return "redirect:/login";

		List<WellInventoryDTO> entries = wellInventoryService.getLatestTodayInventories(wellId);
		for (WellInventoryDTO dto : entries) {
			dto.setBarId(barId); // assign to each DTO
		}

		WellInventoryFormWrapper wrapper = new WellInventoryFormWrapper();
		wrapper.setEntries(entries);
		model.addAttribute("inventoryForm", wrapper);
		return "well-inventory-form";
	}

	@PostMapping("/submit")
	public String submitInventory(@ModelAttribute("inventoryForm") WellInventoryFormWrapper wrapper,
			HttpSession session) {
		Long barId = (Long) session.getAttribute("barId");
		if (barId == null)
			return "redirect:/login";

		wrapper.getEntries().forEach(entry -> entry.setBarId(barId));
		wellInventoryService.saveAllInventories(wrapper.getEntries());

		Long nextWellId = wellInventoryService.getNextWellId(wrapper.getEntries().get(0).getWellId());
		if (nextWellId != null) {
			return "redirect:/well-inventory/entry/" + nextWellId;
		} else {
			return "redirect:thank-you";
		}
	}

	@GetMapping("/thank-you")
	public String showThankYouPage(HttpSession session, Model model) {
		Long barId = (Long) session.getAttribute("barId");
		if (barId == null)
			return "redirect:/login";

		model.addAttribute("barId", barId);
		return "thank-you"; 
	}

}
