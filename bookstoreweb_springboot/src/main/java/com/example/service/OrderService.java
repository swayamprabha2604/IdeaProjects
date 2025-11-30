package com.example.service;

import com.example.entity.CartItem;
import com.example.entity.Order;
import com.example.entity.User;
import com.example.enums.OrderStatus;
import com.example.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepo;

    public void placeOrder(User user, List<CartItem> cartItems) {
        for (CartItem item : cartItems) {
            Order order = new Order();
            order.setUserId(user.getId());
            order.setBookTitle(item.getBook().getTitle());
            order.setQuantity(item.getQuantity());
            order.setOrderDate(LocalDate.now());
            order.setStatus(OrderStatus.PLACED);
            orderRepo.save(order);
        }
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepo.findByUserIdOrderByOrderDateDesc(userId);
    }

    public List<Order> getAllOrders() {
        return orderRepo.findAllByOrderByOrderDateDesc();
    }

    public void updateOrderStatus(Long orderId, String action) {
        orderRepo.findById(orderId).ifPresent(order -> {
            switch (action.toUpperCase()) {
                case "APPROVE" -> order.setStatus(OrderStatus.APPROVED);
                case "REJECT" -> order.setStatus(OrderStatus.REJECTED);
                case "DELIVER" -> order.setStatus(OrderStatus.DELIVERED);
                case "RETURN" -> order.setStatus(OrderStatus.RETURNED);
            }
            orderRepo.save(order);
        });
    }

    public void placeOrder(Long userId, String bookTitle, int quantity) {
    }
}
