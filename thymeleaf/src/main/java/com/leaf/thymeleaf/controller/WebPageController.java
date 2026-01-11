package com.leaf.thymeleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Controller
public class WebPageController {

    @GetMapping("/manuu")
    public String home(Model model) {
       model.addAttribute("id", "24BCA008L");
       model.addAttribute("name", "Maulana Azad National Urdu University  (MANUU)");
       model.addAttribute("email", "dir.admissions@manuu.edu.in");
        model.addAttribute("phoneNumber", "91-040-23120600");
        model.addAttribute("address", "Urdu University Rd, near LNT Towers," +
                " Telecom Nagar, Gachibowli, Khajaguda, Hyderabad, Telangana 500032");
        return "college";
    }

    @GetMapping("/manuu/courses")
    public String courses(Model model) {
        List<String> courses = List.of("B.A", "B.Sc", "B.Com", "B.Ed", "B.Tech", "B.Voc",
                "M.A", "M.Sc", "M.Com", "MBA", "MCA", "M.Tech", "Ph.D");

        model.addAttribute("courses", courses);

        return "courses";
    }

    @GetMapping("/manuu/scholarship")
    public String hostel(Model model) {
        model.addAttribute("isScholarshipAvailable",  true);
        model.addAttribute("isGovernment" , "G");
        List<Integer> seats = List.of(1, 2, 30);
        model.addAttribute("seats", seats);
        return "scholarship";
    }

    @GetMapping("/manuu/contact")
    public String contact(Model model) {
        model.addAttribute("footerContent",  " © 2025 MANUU | All right reserved");
        model.addAttribute("date", LocalDateTime.now());
        return "contact";
    }
}
