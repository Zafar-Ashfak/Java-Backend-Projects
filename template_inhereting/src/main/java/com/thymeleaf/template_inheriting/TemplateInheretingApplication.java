package com.thymeleaf.template_inheriting;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TemplateInheretingApplication {

    public static void main(String[] args) {

        SpringApplication.run(TemplateInheretingApplication.class, args);

        System.out.println("Tomcat started on port:9090");
    }
}
