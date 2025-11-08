package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
		System.out.println("\n=== Primary Health Centre Management System Started ===");
		System.out.println("Access the application at: http://localhost:8080");
		System.out.println("Default login credentials:");
		System.out.println("Admin: admin / admin123");
		System.out.println("Doctor: doctor1 / doctor123");
		System.out.println("Nurse: nurse1 / nurse123");
		System.out.println("Receptionist: receptionist1 / receptionist123");
		System.out.println("======================================================\n");
	}
}
