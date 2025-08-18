package com.example.InsulinCalc.ViewController;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeViewController {
    @GetMapping("/")
    public String home() {
        return "index"; // → templates/index.html
    }
}
