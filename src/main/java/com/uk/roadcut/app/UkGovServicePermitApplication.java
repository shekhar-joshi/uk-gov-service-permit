package com.uk.roadcut.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.uk.roadcut.entity")
public class UkGovServicePermitApplication {

	public static void main(String[] args) {
		System.out.println("service started");
		SpringApplication.run(UkGovServicePermitApplication.class, args);
	}

}