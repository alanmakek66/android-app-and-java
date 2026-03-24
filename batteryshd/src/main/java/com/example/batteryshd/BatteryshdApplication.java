package com.example.batteryshd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BatteryshdApplication {

	public static void main(String[] args) {
		SpringApplication.run(BatteryshdApplication.class, args);
	}

}
