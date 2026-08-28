package com.ronie.ticketnest.user;



import java.net.URI;
import java.util.Optional;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.ronie.ticketnest.email.SendEmailVerificationDTO;
import com.ronie.ticketnest.email.VerifyEmailDTO;
import com.ronie.ticketnest.security.JwtService;
import com.ronie.ticketnest.security.RefreshTokens;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class AuthController {
	
	private final AuthService authService;
	private final JwtService jwtService;

	public AuthController(AuthService authService,JwtService jwtService) {
		this.authService=authService;
		this.jwtService=jwtService;

	}
	
	@GetMapping("check/auth")
	public ResponseEntity<String> checkUserAuthentication(){
		return ResponseEntity.ok()
				.body("Authenticated");
	}
	
	@PostMapping("/auth/login")
	public ResponseEntity<UserResponseDTO> loginUser(@Valid @RequestBody LoginUserRequestDTO loginRequest){
		Users user=authService.login(loginRequest.email(),loginRequest.password() );
		UserResponseDTO userResponse=new UserResponseDTO(user.getName(),user.getEmail(),user.getRole());
		String accessToken=jwtService.generateAccessToken(user);
		String accessCookie=jwtService.generateAccessCookie(accessToken);

		String refreshToken = jwtService.generateRefreshToken(user);
		authService.rotateRefreshToken(user, refreshToken);
		String refreshCookie=jwtService.generateRefreshCookie(refreshToken);
		
		
		
		return ResponseEntity.ok()
	            .header(HttpHeaders.SET_COOKIE, accessCookie)
	            .header(HttpHeaders.SET_COOKIE, refreshCookie)
	            .body(userResponse);	
	}
	
	
	@PostMapping("/auth/email-verification/otp")
	public ResponseEntity<Void> sendEmailVerification(@RequestBody SendEmailVerificationDTO request) {
		authService.sendVerificationOTP(request.email());
		return ResponseEntity.ok().build();
	}
	
	@PostMapping("/auth/email-verification/verify")
	public ResponseEntity<Boolean> verifyEmail(@RequestBody VerifyEmailDTO request) {
		boolean isVerified=authService.verifyEmail(request.email(),request.otp());
		return ResponseEntity.ok().body(isVerified);
	}
	
	
	@PostMapping("/auth/signup")
	public ResponseEntity<UserResponseDTO> signUpUser(@Valid @RequestBody CreateUserRequestDTO createUserRequest){
		Users user=authService.signup(createUserRequest.name(), createUserRequest.email(), createUserRequest.password(), createUserRequest.role());
		UserResponseDTO userResponse=new UserResponseDTO(user.getName(),user.getEmail(),user.getRole());
		URI location=URI.create("users/"+user.getId());
		return ResponseEntity.created(location)
	            .body(userResponse);	
	}
	
	@PostMapping("/auth/refresh")
	public ResponseEntity<Void> refresh(HttpServletRequest request) {

	    Optional<RefreshTokens> optionalToken =
	            authService.validateRefreshToken(request);

	    if (optionalToken.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    }

	    RefreshTokens oldToken = optionalToken.get();
	    Users user = oldToken.getUser();

	    String accessToken = jwtService.generateAccessToken(user);
	    String refreshToken = jwtService.generateRefreshToken(user);
		authService.rotateRefreshToken(user, refreshToken);

	    String accessCookie = jwtService.generateAccessCookie(accessToken);
	    String refreshCookie = jwtService.generateRefreshCookie(refreshToken);

	    return ResponseEntity.noContent()
	            .header(HttpHeaders.SET_COOKIE, accessCookie)
	            .header(HttpHeaders.SET_COOKIE, refreshCookie)
	            .build();
	}
		
	@PostMapping("/auth/logout")
	public ResponseEntity<Void> logout(HttpServletRequest request,HttpServletResponse response){
		authService.logout(request, response);
		return ResponseEntity.noContent()
				.build();
	}
	
	
	

}
