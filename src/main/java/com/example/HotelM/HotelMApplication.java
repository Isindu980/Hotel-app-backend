package com.example.HotelM;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HotelMApplication {

	public static void main(String[] args) {

		SpringApplication.run(HotelMApplication.class, args);
	}

}
