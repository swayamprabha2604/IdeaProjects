package com.example.controller;

import com.example.entity.Book;
import com.example.entity.User;
import com.example.service.BookService;
import com.example.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.entity.User;



import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private UserService userService;

    // Login logic
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        @RequestParam String role,
                        HttpSession session) {

        User user = userService.authenticate(username, password, role);
        if (user != null) {
            session.setAttribute("user", user);
            if (role.equals("admin")) return "redirect:/admin/dashboard";
            else return "redirect:/user/dashboard";
        }
        return "redirect:/?error";
    }

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "user-dashboard";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("books", bookService.findAll());
        return "admin-dashboard";
    }

    // CRUD for Admin
    @GetMapping("/admin/book/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/admin/book/save")
    public String saveBook(@ModelAttribute Book book) {
        bookService.save(book);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/book/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = (Book) bookService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
        model.addAttribute("book", book);
        return "edit-book";
    }

    @PostMapping("/admin/book/update")
    public String updateBook(@ModelAttribute Book book) {
        bookService.updateBook(book.getId(), book);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/admin/book/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteById(id);
        return "redirect:/admin/dashboard";
    }

    // View book for User
    @GetMapping("/books/view/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        Book book = (Book) bookService.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid ID"));
        model.addAttribute("book", book);
        return "view-book";
    }

    // Borrow, Return, Buy (Add these mappings later)
}
