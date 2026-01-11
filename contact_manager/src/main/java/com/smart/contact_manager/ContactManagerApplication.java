package com.smart.contact_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ContactManagerApplication {

	public static void main(String[] args) {

		SpringApplication.run(ContactManagerApplication.class, args);

        System.out.println("Tomcat started on port:8080");
	}

}
