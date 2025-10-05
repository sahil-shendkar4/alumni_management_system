package com.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import com.entity.AlumniDetails;
import com.repository.UserRepository;
import com.service.JWTService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private final JWTService jwtService;
	@Autowired
	private final UserDetailsService userDetailsService;
//	    private final TokenBlacklistService blacklistService;
	@Autowired
	private final HandlerExceptionResolver handlerExceptionResolver;

	@Override
	protected void doFilterInternal(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response,
			@NonNull FilterChain filterChain) throws ServletException, IOException {

		String path = request.getServletPath();

		// ⛔ Skip JWT check for login & register endpoints
		if (path.startsWith("/api/v1/auth/loginuser") || path.startsWith("/api/v1/auth/registeruser")) {
			filterChain.doFilter(request, response);
			return;
		}

		final String authHeader = request.getHeader("Authorization");
		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			log.debug("Authentication header : {}", authHeader);
			log.warn("Authentication header is null/non-bearer for ");
			filterChain.doFilter(request, response);
			return;
		}

		try {
			final String jwt = authHeader.substring(7);
			final String userEmail = jwtService.extractUsername(jwt);

			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//			&& !blacklistService.isBlacklisted(userEmail
			if (userEmail != null && authentication == null) {
				log.info("No existing authentication header");
				UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);
				if (jwtService.isTokenValid(jwt, userDetails)) {
					UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(userDetails,
							null, userDetails.getAuthorities());
					authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(authToken);
				} else {
					log.warn("Authentication failed: Invalid or expired token for user {}", userEmail);
//					AlumniDetails user = userRepository.findByEmail(userEmail)
//							.orElseThrow(() -> new UsernameNotFoundException(userEmail));
					throw new RuntimeException("Invalid or expired token");

//					user.setBlacklisted(true);
//					userRepository.save(user);
				}
			}

			filterChain.doFilter(request, response);
		} catch (Exception exception) {
			log.error(exception.getMessage());
			handlerExceptionResolver.resolveException(request, response, null, exception);
		}
	}
}