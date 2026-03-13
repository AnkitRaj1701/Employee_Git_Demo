package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication//componentscan
public class EmployeeManagementApplication {

	public static void main(String[] args) {
		System.out.println("first line in sts after");
		System.out.println("secondline in sts after");
		
		SpringApplication.run(EmployeeManagementApplication.class, args);
	}

}
