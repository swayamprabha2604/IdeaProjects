package com.example.controller;

import com.example.entity.*;
import com.example.service.BookService;
import com.example.service.TransactionService;
import com.example.service.OrderService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    @Autowired
    private BookService bookService;

    @Autowired
    private TransactionService txService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    // ✅ USER DASHBOARD
    @GetMapping("/user/dashboard")
    public String dashboard(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "user-dashboard";
    }

    // ✅ ADD TO CART
    @PostMapping("/user/add-to-cart/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
            if (cart == null) cart = new ArrayList<>();

            boolean exists = false;
            for (CartItem item : cart) {
                if (item.getBook().getId().equals(id)) {
                    item.setQuantity(item.getQuantity() + 1);
                    exists = true;
                    break;
                }
            }

            if (!exists) {
                cart.add(new CartItem(book, 1));
            }

            session.setAttribute("cart", cart);
        }
        return "redirect:/user/dashboard";
    }

    // ✅ REMOVE FROM CART
    @PostMapping("/user/remove-from-cart/{id}")
    public String removeFromCart(@PathVariable Long id, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null) {
            cart.removeIf(item -> item.getBook().getId().equals(id));
            session.setAttribute("cart", cart);
        }
        return "redirect:/user/cart";
    }

    // ✅ UPDATE CART
    @PostMapping("/user/update-cart")
    public String updateCart(@RequestParam Long bookId, @RequestParam String action, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart != null) {
            for (CartItem item : cart) {
                if (item.getBook().getId().equals(bookId)) {
                    if ("increase".equals(action)) {
                        item.setQuantity(item.getQuantity() + 1);
                    } else if ("decrease".equals(action) && item.getQuantity() > 1) {
                        item.setQuantity(item.getQuantity() - 1);
                    }
                    break;
                }
            }
        }
        session.setAttribute("cart", cart);
        return "redirect:/user/cart";
    }

    // ✅ VIEW CART
    @GetMapping("/user/cart")
    public String viewCart(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();
        model.addAttribute("cart", cart);
        double total = cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
        model.addAttribute("total", total);
        return "cart";
    }

    // ✅ CONFIRM ORDER
    @PostMapping("/user/confirm-order")
    public String confirmOrder(HttpSession session) {
        User user = (User) session.getAttribute("user");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (user != null && cart != null && !cart.isEmpty()) {
            orderService.placeOrder(user, cart);
            session.removeAttribute("cart");
        }
        return "order_success";
    }

    // ✅ BORROW BOOK
    @PostMapping("/user/borrow/{bookId}")
    public String borrow(@PathVariable Long bookId, HttpSession session) {
        User user = (User) session.getAttribute("user");
        Book book = bookService.getBookById(bookId);
        txService.requestBorrow(user, book);
        return "redirect:/user/dashboard";
    }

    // ✅ RETURN BOOK
    @PostMapping("/user/return/{txId}")
    public String returnBook(@PathVariable Long txId) {
        txService.requestReturn(txId);
        return "redirect:/user/history";
    }

    // ✅ BORROW HISTORY
    @GetMapping("/user/history")
    public String history(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        List<Transaction> list = txService.getUserTransactions(user);
        model.addAttribute("transactions", list);
        return "user_history";
    }

    // ✅ ORDER HISTORY (NEW)
    @GetMapping("/orders")
    public String viewUserOrders(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            List<Order> orders = orderService.getOrdersByUser(user.getId());
            model.addAttribute("orders", orders);
        }
        return "user_history"; // Create this JSP
    }
}
