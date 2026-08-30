package com.pack.spring_git_project.controller;

import java.util.List;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pack.spring_git_project.empservice.EmployeeService;
import com.pack.spring_git_project.entity.Employee;
import com.pack.spring_git_project.security.User;
import com.pack.spring_git_project.security.UserRepo;

@RestController
public class EmployeeController {

	private final EmployeeService empService;
	private final UserRepo userRepo;
	private final PasswordEncoder passwordEncoder;

	public EmployeeController(EmployeeService empService,UserRepo userRepo,PasswordEncoder passwordEncoder) {
		this.empService = empService;
		this.userRepo = userRepo;
		this.passwordEncoder=passwordEncoder;
	}
	

	//not secured
	@GetMapping("/get")
	public String get() {
		return "Welcome Home";
	}
	
	// test secure api
	@GetMapping("/api")
	public String check() {
		return "Verified ! Welcome Home";
	}

	
	@PostMapping("/register")
	public String registerUser(@RequestBody User user) {
		// 1. Validation: Prevent duplicate usernames
		System.out.println("--- Jackson Deserialization Test ---");
	    System.out.println("Extracted userName: " + user.userName);
	    System.out.println("Extracted password: " + user.password);
		if (userRepo.findByUserName(user.userName) != null) {
			return "Registration Failed: Username is already taken!";
		}

		// 2. Security: Intercept and hash the plain-text password
		user.password = passwordEncoder.encode(user.password);

		// 3. Database: Save the updated user entity
		userRepo.save(user);
		return "User registered successfully with encrypted password!";
	}


	@GetMapping("/getEmp")
	public List<Employee> getEmp() {
		List<Employee> list = empService.findAllEmployee();
		return list;
	}

	@PostMapping("/addEmp")
	public Employee addEmp(@RequestBody Employee emp) {
		Employee savedEmp = empService.addEmployee(emp);
		return emp;
	}
	/*
	@PostMapping("/register")
	public String addEmp(@RequestParam("str") String str) {

		return "Received Query Parameter: " + str;
	}
	*/
}
