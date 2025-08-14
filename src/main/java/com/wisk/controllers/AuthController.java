package com.wisk.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.wisk.entities.UserMgm;
import com.wisk.repository.UserRepository;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class AuthController {

	private final UserRepository userRepo;

	@GetMapping("/login")
	public String showLoginForm() {
		return "login";
	}

	@PostMapping("/login")
	public String doLogin(@RequestParam String username, @RequestParam String password, HttpSession session,
			Model model) {
		UserMgm user = userRepo.findByUsernameAndPassword(username, password);

		if (user == null) {
			model.addAttribute("error", "Invalid username or password");
			return "login";
		}

		// Store barId in session
		session.setAttribute("barId", user.getBar().getId());
		session.setAttribute("username", user.getUsername());

		return "redirect:/stockroom/form";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
