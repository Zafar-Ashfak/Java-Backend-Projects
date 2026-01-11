package com.thymeleaf.template_inheriting.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebPageController {

    @GetMapping("/easekart")
    public String home() {
        return "index";
    }

    @GetMapping("/easekart/about")
    public String about() {
        return "about";
    }

    @GetMapping("/easekart/contact")
    public String contact() {
        return "contact";
    }

    @GetMapping("/easekart/services")
    public String services() {
        return "services";
    }
}
