package com.example.entity;

public class CartItem {

    private Book book;
    private int quantity;

    public CartItem(Book book, int quantity) {
        this.book = book;
        this.quantity = quantity;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // You can modify this if your Book entity has a price field
    public double getTotalPrice() {
        return quantity * 100; // fixed price (e.g., 100) per book (or use book.getPrice() if available)
    }
}
