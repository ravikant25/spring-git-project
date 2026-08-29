package com.pack.spring_git_project.empRepo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pack.spring_git_project.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>{

}
