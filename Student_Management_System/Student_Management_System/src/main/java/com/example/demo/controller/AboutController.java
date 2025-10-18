package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AboutController {

    @GetMapping({"/about", "/"})
    public String about() {
        return "about"; // maps to src/main/resources/templates/about.html
    }
}
