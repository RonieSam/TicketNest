package com.ronie.ticketnest.user;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.security.JwtService;
import com.ronie.ticketnest.security.RefreshTokenRepository;
import com.ronie.ticketnest.security.RefreshTokens;

import jakarta.persistence.EntityExistsException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;


@Service
public class AuthService {
	
	private final AuthenticationManager authManager;
	private final UserRepository userRepository ;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	private final RefreshTokenRepository refreshTokenRepository;
	
	AuthService(RefreshTokenRepository refreshTokenRepository,AuthenticationManager authManager,UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtService){
		this.authManager=authManager;
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
		this.jwtService=jwtService;
		this.refreshTokenRepository=refreshTokenRepository;
	}
	
	public Users login(String email,String password) {
		try{
			authManager.authenticate(new UsernamePasswordAuthenticationToken(email,password));
		}
		catch(Exception e) {
			e.printStackTrace();
			throw e;
		}
		Users user=userRepository.findByEmail(email);
		return user;
	}
	
	public Users signup(String name,String email,String password,UserRoles role) {
		if(userRepository.existsByEmail(email)) {
	        throw new EntityExistsException();
	    }
		
		Users user=new Users(email,name,passwordEncoder.encode(password),role);
		userRepository.save(user);
		return user;
	}
	
	public Optional<RefreshTokens> validateRefreshToken(HttpServletRequest request) {
	    String token = null;

	    if (request.getCookies() != null) {
	        for (Cookie cookie : request.getCookies()) {
	            if ("RefreshToken".equals(cookie.getName())) {
	                token = cookie.getValue();
	                break;
	            }
	        }
	    }

	    if (token == null) {
	        return Optional.empty();
	    }
	    

	    try {
	        RefreshTokens refreshToken = refreshTokenRepository
	                .findByRefreshToken(token)
	                .orElse(null);

	        if (refreshToken == null) {
	            return Optional.empty();
	        }

	        if (jwtService.isTokenExpired(token)) {
	            refreshTokenRepository.delete(refreshToken);
	            return Optional.empty();
	        }

	        return Optional.of(refreshToken);

	    } catch (Exception e) {
	    		e.printStackTrace();
	    		return Optional.empty();
	        
	    }
	}
	
	@Transactional
    public void rotateRefreshToken(Users user, String refreshToken) {
        refreshTokenRepository.deleteByUser(user);
        refreshTokenRepository.flush();
        refreshTokenRepository.save(new RefreshTokens(refreshToken, user));
    }
}