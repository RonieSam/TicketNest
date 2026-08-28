package com.ronie.ticketnest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class TicketnestApplication {

	public static void main(String[] args) {
		SpringApplication.run(TicketnestApplication.class, args);
	}

}
