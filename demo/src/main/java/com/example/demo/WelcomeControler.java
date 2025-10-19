package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeControler {
	@GetMapping("/test")
	public String Welcome() { 
		return "This is my first API";
	}
	

}
