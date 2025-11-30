package com.example.controller;

import com.example.entity.Order;
import com.example.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/users")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place-order")
    public String placeOrder(@RequestParam String bookTitle,
                             @RequestParam int quantity,
                             HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            orderService.placeOrder(userId, bookTitle, quantity);
        }
        return "redirect:/user/orders";
    }

    @GetMapping("/orders")
    public String viewOrders(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        if (userId != null) {
            List<Order> orders = orderService.getOrdersByUser(userId);
            model.addAttribute("orders", orders);
        }
        return "user-orders";
    }
}
