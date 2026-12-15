package main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
	@GetMapping("/")
	public String home() {
	    return "index";
	}

	@GetMapping("/register")
	public String register() {
	    return "register";
	}

	@GetMapping("/dashboard")
	public String dashboard() {
	    return "dashboard";
	}
}