package com.ronie.ticketnest.security;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
public class CustomSecurityConfiguration {
	
	JwtFilter  jwtFilter;
	public CustomSecurityConfiguration(JwtFilter jwtFilter) {
		this.jwtFilter=jwtFilter;
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		return http
				.csrf(customizer->customizer.disable())
				.authorizeHttpRequests(request->request
						.requestMatchers("/auth/login","/auth/signup","/auth/logout","/auth/refresh","/auth/logout","/h2-console/**").permitAll()
						.requestMatchers("/admin/**").hasRole("ADMIN")
						.requestMatchers("/theater/**").hasAnyRole("ADMIN","THEATER_OWNER")
						.anyRequest().authenticated())
				.headers(headers ->
					headers.frameOptions(frame -> frame.disable())
				)
				.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
				.cors(cors->cors.configurationSource(request->{
					var config=new CorsConfiguration();
					config.setAllowedOrigins(List.of("https://dev-forge-alpha.vercel.app","http://localhost:3000"));
					config.setAllowedMethods(List.of("*"));
					config.setAllowedHeaders(List.of("*"));
					config.setAllowCredentials(true);
					return config;
				}))
				.httpBasic(httpBasic->httpBasic.disable())
				.build();
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
		return config.getAuthenticationManager();
	}
}
