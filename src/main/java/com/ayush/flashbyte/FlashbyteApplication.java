package com.ayush.flashbyte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class FlashbyteApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlashbyteApplication.class, args);
	}

}
