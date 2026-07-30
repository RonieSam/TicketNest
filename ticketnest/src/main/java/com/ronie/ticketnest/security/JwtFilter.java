package com.ronie.ticketnest.security;

import java.io.IOException;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.ronie.ticketnest.exception.InvalidTokenException;
import com.ronie.ticketnest.exception.TokenExpiredException;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	JwtService jwtService;
	CustomUserDetailsService userDetailsService;

	public JwtFilter(JwtService jwtService, CustomUserDetailsService userDetailsService) {
		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		if (request.getRequestURI().startsWith("/auth")) {
			filterChain.doFilter(request, response);
			return;
		}

		String email = null;
		String token = null;

		if (request.getCookies() != null) {
			Cookie[] cookies = request.getCookies();
			for (Cookie c : cookies) {
				if ("AccessToken".equals(c.getName())) {
					token = c.getValue();
				}
			}
		}
		try {
			if (token != null) {
				email = jwtService.extractUserEmail(token);
			}

			if (email != null) {
				CustomUserDetails userDetails = userDetailsService.loadUserByUsername(email);
				if (email.equals(userDetails.getUsername()) && !jwtService.isTokenExpired(token)) {
					UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(
							userDetails, null, userDetails.getAuthorities());
					usernamePasswordAuthenticationToken
							.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
					SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);

				}

			}
		} catch (TokenExpiredException | InvalidTokenException e) {
			SecurityContextHolder.clearContext();

			response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			response.setContentType("text/plain");
			response.getWriter().write(e.getMessage());

			return;
		}
		filterChain.doFilter(request, response);

	}

}
