package com.service;

import java.util.Map;
import java.util.function.Function;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.core.userdetails.UserDetails;

//import com.security.CustomUserService;

import io.jsonwebtoken.Claims;

public interface JWTService {

	String extractUsername(String token);

	<T> T extractClaim(String token, Function<Claims, T> claimsResolver);

	String generateToken(UserDetails userDetails);

	String generateToken(Map<String, Object> extraClaims, UserDetails userDetails);

	long getExpirationTime();

	boolean isTokenValid(String token, UserDetails userDetails);

	String extractTokenFromRequest(HttpServletRequest request);

}
