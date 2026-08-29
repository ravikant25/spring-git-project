package com.pack.spring_git_project.empservice;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pack.spring_git_project.empRepo.EmployeeRepository;
import com.pack.spring_git_project.entity.Employee;

@Service
public class EmployeeService {
	
private final EmployeeRepository empRepo;
	
	public EmployeeService (EmployeeRepository empRepo) {
		this.empRepo = empRepo;
	}

	public List<Employee> findAllEmployee() {
		List<Employee> list = empRepo.findAll();
		return list;
	}
	
	public Employee addEmployee(Employee emp) {
		Employee savedEmp = empRepo.save(emp);
		return savedEmp;
	}

}
