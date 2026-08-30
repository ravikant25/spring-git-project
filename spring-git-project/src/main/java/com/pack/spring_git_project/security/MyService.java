package com.pack.spring_git_project.security;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.pack.spring_git_project.empRepo.EmployeeRepository;
import com.pack.spring_git_project.entity.Employee;

@Component
public class MyService implements UserDetailsService{

	private final UserRepo userRepo;
	
	public MyService (UserRepo userRepo) {
		this.userRepo = userRepo;
	}
	

	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
	Optional<User> user= Optional.of(userRepo.findByUserName (username));
	return new UserDetailsImp( user.orElseThrow(()-> 
				new UsernameNotFoundException("Usernjame not found "+username)));
	
	}

	
}
