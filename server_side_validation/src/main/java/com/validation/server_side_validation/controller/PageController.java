package com.validation.server_side_validation.controller;

import com.validation.server_side_validation.entities.SignupData;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PageController {

    @GetMapping("/signup")
    public String signupPage(Model model) {
        model.addAttribute("signupData", new SignupData());
        return "signup";
    }

    @PostMapping("/submit")
    public String submitForm(@Valid @ModelAttribute("signupData") SignupData signupData, BindingResult result) {
        if (result.hasErrors()) {
            return "signup";
        }

        return "submit";

    }
}
