package com.pack.spring_git_project.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pack.spring_git_project.empservice.EmployeeService;
import com.pack.spring_git_project.entity.Employee;

@RestController
public class EmployeeController {
	
	private final EmployeeService empService;
	
	public EmployeeController(EmployeeService empService) {
		this.empService = empService;
	}

	@GetMapping("/getEmp")
	public List<Employee> get() {
		List<Employee> list = empService.findAllEmployee();
		return list;
	}
	
	@PostMapping("/addEmp")
	public Employee addEmp(@RequestBody Employee emp) {
		Employee savedEmp = empService.addEmployee(emp);
		return emp;
	}
}
