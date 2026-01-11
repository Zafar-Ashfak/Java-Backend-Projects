package com.validation.server_side_validation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ServerSideValidationApplication {

    public static void main(String[] args) {

        SpringApplication.run(ServerSideValidationApplication.class, args);

        System.out.println("Tomcat server started on port:8181");
    }

}
