package com.ems.code.security;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Service
public class JWTUtilizer {
	private String SECRET_KEY_STRING = "eyJhcGkta2V5ijogllY0TkpDd0V5NFitZ1JEZDUwcHFIM2hkdmJaR0dqV1Vuln0=";
	private SecretKey key = Keys.hmacShaKeyFor(SECRET_KEY_STRING.getBytes());
	
	public String generateJWTToken(String username, String role) {
	Map<String, Object> mp = new HashMap<>();
	mp.put("username", username);
	mp.put("role", role);
	return Jwts.builder().
			setClaims(mp)
			.setSubject(username)
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 2))
			.signWith(key, SignatureAlgorithm.HS256)
			.compact();
	}
	public Map<String, String> validateToken(String token){
		Map<String, String> res = new HashMap<>();
		try {
			Claims c = Jwts.parserBuilder()
					.setSigningKey(key)
					.build()
					.parseClaimsJws(token)
					.getBody();
			
			res.put("username", c.get("username", String.class));
			res.put("role", c.get("role", String.class));
			res.put("code", "200");
		} catch (Exception e) {
			res.put("code", "401");
			res.put("error", e.getMessage());
		}
		return res;
	}
	
}
