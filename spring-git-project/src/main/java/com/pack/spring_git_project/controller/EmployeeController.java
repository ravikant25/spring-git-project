package com.pack.spring_git_project.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

	@GetMapping("/")
	public String get() {
		return "Hi Welcome.";
	}
}
