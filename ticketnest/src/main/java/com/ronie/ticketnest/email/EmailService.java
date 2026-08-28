package com.ronie.ticketnest.email;

import java.util.Random;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.ronie.ticketnest.exception.EmailNotVerifiedException;
import com.ronie.ticketnest.redis.RedisService;

import ch.qos.logback.core.util.Duration;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	private final JavaMailSender mailSender;
	private final RedisService redisService;

    public EmailService(JavaMailSender mailSender, RedisService redisService) {
        this.mailSender = mailSender;
		this.redisService = redisService;
    }
    
    
    @Async
    public void sendEmailVerification(String email) {
    		String otp = String.format("%06d", new Random().nextInt(1_000_000));
    		try {
	    	MimeMessage message = mailSender.createMimeMessage();
	
	    	MimeMessageHelper helper = new MimeMessageHelper(message, true);
	    		helper.setTo(email);
	    		helper.setSubject("TicketNest Email Verification");
	    		helper.setText(
	    				"<h2>TicketNest</h2>" +
	    						"<p>Your verification OTP is:</p>" +
	    						"<h1>" + otp + "</h1>" +
	    						"<p>This OTP expires in 10 minutes.</p>",
	    						true
	    				);
	    		
	    		mailSender.send(message);
	    		redisService.setEmailVerificationOTP(email, otp);
	    		
	    	}
	    	catch(MessagingException e) {
	    		throw new EmailNotVerifiedException("Email verification failed try again");
	    	}
    }
}
