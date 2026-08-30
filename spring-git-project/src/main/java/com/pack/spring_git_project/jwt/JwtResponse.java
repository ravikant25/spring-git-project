package com.pack.spring_git_project.jwt;

import org.springframework.stereotype.Component;

@Component
public class JwtResponse {

	public String token;

	public JwtResponse(String token) {
		super();
		this.token = token;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public JwtResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
