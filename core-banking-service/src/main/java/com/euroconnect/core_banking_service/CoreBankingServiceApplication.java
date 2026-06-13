package com.euroconnect.core_banking_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CoreBankingServiceApplication {

	public static void main(String[] args) {
		java.util.Locale.setDefault(java.util.Locale.ENGLISH);
		SpringApplication.run(CoreBankingServiceApplication.class, args);
	}

}
