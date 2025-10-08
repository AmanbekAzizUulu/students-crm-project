package com.dandaev.edu.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

	@GetMapping("/health")
	public String health() {
		return "✅ Student Management System is running!";
	}

	@GetMapping("/")
	public String home() {
		return "🚀 Welcome to Student Management System! Use /api/v1/students to get students list";
	}
}
