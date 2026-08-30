package com.pack.spring_git_project.jwt;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtToken {
	
	public static final String SECRET = "5367566859703373367639792F423F452848284D6251655468576D5A71347437";

	public String generateToken(String userName) {
		Map<String, Object> claim = new HashMap<String, Object>();
		
		return tokenGeneration(claim,userName);
	}

	private String tokenGeneration(Map<String, Object> claim, String userName) {
		return Jwts.builder().setClaims(claim)
		.setSubject(userName)
		.setIssuedAt(new Date())
		.setExpiration(new Date(System.currentTimeMillis()+ 1000 * 60 * 60))
		.signWith(getKeyInByte(), SignatureAlgorithm.HS256)
		 .compact();

	}

	private Key getKeyInByte() {
		byte[] keyInBytes = Decoders.BASE64.decode(SECRET);
		return Keys.hmacShaKeyFor(keyInBytes);
	}
}
