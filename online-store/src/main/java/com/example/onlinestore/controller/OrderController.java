package com.example.onlinestore.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String orderPage(HttpSession session, Model model) {

        List<String> previousOrders =
                (List<String>) session.getAttribute("previousOrders");

        if (previousOrders == null) {
            previousOrders = new ArrayList<>();
        }

        model.addAttribute("previousOrders", previousOrders);

        return "orders";
    }

    @GetMapping("/success")
    public String successPage(HttpSession session, Model model) {

        List<String> cart =
                (List<String>) session.getAttribute("cart");

        if (cart == null) {
            cart = new ArrayList<>();
        }

        // Save current cart items as previous orders
        List<String> previousOrders =
                (List<String>) session.getAttribute("previousOrders");

        if (previousOrders == null) {
            previousOrders = new ArrayList<>();
        }

        previousOrders.addAll(cart);

        session.setAttribute("previousOrders", previousOrders);

        // Send current order to success page
        model.addAttribute("cart", cart);

        // Clear current cart
        session.removeAttribute("cart");

        return "order-success";
    }
}