package com.cicd.cicd.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestingController {
	
	@GetMapping("/lasha")
	public String hello() {
		return "han v lasha suttabaaz";
	}
	
	@GetMapping("/goyal")
	public String games() {
		return "gaming aa oyy";
	}
}
