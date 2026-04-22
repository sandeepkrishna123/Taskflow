package com.example.Taskflow.security;

import java.security.Key;
import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
private  final String SECRET="mysecretkeymysecretkeymysecretkey";

private Key getsignkey() {
	return Keys.hmacShaKeyFor(SECRET.getBytes());
}
public String generatetoken(String email) {
	return Jwts.builder()
			.setSubject(email)
			.setIssuedAt(new Date())
			.setExpiration(new Date(System.currentTimeMillis()+1000*60*5))
			.signWith(getsignkey(),io.jsonwebtoken.SignatureAlgorithm.HS256)
			.compact();
}

public String extractEmail(String token) {
    return Jwts.parserBuilder()
            .setSigningKey(getsignkey())
            .build()
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
}
public boolean isDatexpired(String token) {
	Date exipry= Jwts.parserBuilder()
			.setSigningKey(getsignkey())
			.build()
			.parseClaimsJws(token)
			.getBody()
			.getExpiration();
	return exipry.before(new Date());
}
public boolean validateToken(String token) {
    try {
        return !isDatexpired(token);
    } catch (Exception e) {
        return false;
    }
}
}
