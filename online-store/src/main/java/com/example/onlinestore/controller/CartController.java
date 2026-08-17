package com.example.onlinestore.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class CartController {

    @GetMapping("/cart")
    public String cartPage(
            @RequestParam String product,
            HttpSession session,
            Model model) {

        List<String> cart = (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        if (product.equals("laptop")) {
            cart.add("Laptop - ₹55,000");
        }

        else if (product.equals("phone")) {
            cart.add("Phone - ₹30,000");
        }

        else if (product.equals("watch")) {
            cart.add("Smart Watch - ₹8,000");
        }

        else if (product.equals("headphones")) {
            cart.add("Headphones - ₹5,000");
        }

        session.setAttribute("cart", cart);

        model.addAttribute("cart", cart);

        return "cart";
    }
}