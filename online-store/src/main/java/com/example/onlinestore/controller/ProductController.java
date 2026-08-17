package com.example.onlinestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/")
    public String homePage() {
        return "home";
    }

    @GetMapping("/laptop")
    public String laptopPage() {
        return "laptop";
    }

    @GetMapping("/phone")
    public String phonePage() {
        return "phone";
    }

    @GetMapping("/watch")
    public String watchPage() {
        return "watch";
    }

    @GetMapping("/headphones")
    public String headphonesPage() {
        return "headphones";
    }
}