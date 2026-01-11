package com.smart.contact_manager.controller;

import com.smart.contact_manager.dao.UserRepository;
import com.smart.contact_manager.entities.User;
import com.smart.contact_manager.helper.Message;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @GetMapping("/contact-manager/")
    public String home(Model model) {
        model.addAttribute("title", "Home - Contact Manager");
        return "index";
    }

    @GetMapping("/contact-manager/about")
    public String about(Model model) {
        model.addAttribute("title", "About - Contact Manager");
        return "about";
    }

    @GetMapping("/contact-manager/login")
    public String login(Model model) {
        model.addAttribute("title", "Login - Contact Manager");
        return "login";
    }

    @GetMapping("/contact-manager/signup")
    public String signup(Model model) {
        model.addAttribute("title", "Signup - Contact Manager");
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/contact-manager/submit")
    public String submit(
            @Valid @ModelAttribute("user") User user,
            BindingResult result,
            @RequestParam(value = "agreement", defaultValue = "false") boolean agreement,
            Model model,
            HttpSession session) {
        try {
            if (!agreement) {
                throw new Exception("You have not agreed Terms and Conditions");
            }

            if (result.hasErrors()) {
                System.out.println("Error" +  result.getAllErrors());
                return "signup";
            }

            user.setRole("ROLE_USER");
            user.setImageUrl("default.jpg");
            user.setEnabled(true);
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);

            model.addAttribute("user", new User());
            session.setAttribute("message", new Message("Registered  successfully !!", "alert-success"));
            return "signup";
        } catch (Exception e) {
            model.addAttribute("user", user);
            session.setAttribute("message", new Message("Something went wrong !! " + e.getMessage(), "alert-danger"));
            return "signup";
        }
    }

}
