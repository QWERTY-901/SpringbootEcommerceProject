package com.echelonIndustries.ecommerce.CONTROLLER;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("/app/")
public class Controller {
	
	@GetMapping("/home")
	private String home() {
		return "You have reached Home, Thank you!!";
	}
	
	@PostMapping("/register")
	

}
