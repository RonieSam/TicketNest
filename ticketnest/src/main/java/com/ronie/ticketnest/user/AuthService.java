package com.ronie.ticketnest.user;

import java.util.Optional;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.email.EmailService;
import com.ronie.ticketnest.exception.EmailNotVerifiedException;
import com.ronie.ticketnest.exception.InvalidTokenException;
import com.ronie.ticketnest.redis.RedisService;
import com.ronie.ticketnest.security.JwtService;
import com.ronie.ticketnest.security.RefreshTokenRepository;
import com.ronie.ticketnest.security.RefreshTokens;

import jakarta.persistence.EntityExistsException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.transaction.Transactional;


@Service
public class AuthService {
	
	private final AuthenticationManager authManager;
	private final UserRepository userRepository ;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	private final RefreshTokenRepository refreshTokenRepository;
	private final EmailService emailService;
	private final RedisService redisService;
	
	AuthService(EmailService emailService,RefreshTokenRepository refreshTokenRepository,AuthenticationManager authManager,UserRepository userRepository,PasswordEncoder passwordEncoder,JwtService jwtService, RedisService redisService){
		this.authManager=authManager;
		this.userRepository=userRepository;
		this.passwordEncoder=passwordEncoder;
		this.jwtService=jwtService;
		this.refreshTokenRepository=refreshTokenRepository;
		this.emailService=emailService;
		this.redisService = redisService;
	}
	
	public Users login(String email,String password) {
		try{
			authManager.authenticate(new UsernamePasswordAuthenticationToken(email,password));
		}
		catch(Exception e) {
			throw e;
		}
		Users user=userRepository.findByEmail(email);
		if(!user.isEmailVerified())throw new EmailNotVerifiedException("Verify email");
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
	
	public void sendVerificationOTP(String email) {
		emailService.sendEmailVerification(email);
	}
	
	
	@Transactional
	public boolean verifyEmail(String email,String otp) {
		if(!redisService.VerifyOTP(email, otp))throw new EmailNotVerifiedException("OTP is not correct");
		Users user=userRepository.findByEmail(email);
		user.setEmailVerified(true);
		return true;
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
	    		return Optional.empty();
	        
	    }
	}
	
	public void logout(HttpServletRequest request,HttpServletResponse response) {
		String token = null;

	    if (request.getCookies() != null) {
	        for (Cookie cookie : request.getCookies()) {
	            if ("RefreshToken".equals(cookie.getName())) {
	                token = cookie.getValue();
	                break;
	            }
	        }
	    }
	  
	    if (token != null) {
	        refreshTokenRepository.deleteByRefreshToken(token);
	    }
	    clearCookie(response,"RefreshToken","/auth/refresh");
	    clearCookie(response,"AccessToken","/");
		SecurityContextHolder.clearContext();
		
	}
	
	private void clearCookie(HttpServletResponse response, String name, String path) {
	    Cookie cookie = new Cookie(name, "");
	    cookie.setHttpOnly(true);
	    cookie.setSecure(false); // true in production (HTTPS)
	    cookie.setPath(path);
	    cookie.setMaxAge(0);

	    response.addCookie(cookie);
	}
	
	
	@Transactional
    public void rotateRefreshToken(Users user, String refreshToken) {
        refreshTokenRepository.deleteByUser(user);
        refreshTokenRepository.flush();
        refreshTokenRepository.save(new RefreshTokens(refreshToken, user));
    }
}