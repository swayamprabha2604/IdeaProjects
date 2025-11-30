package com.example.runner;

import com.example.entity.Book;
import com.example.service.BookService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Scanner;

//@Component
public class AppRunner implements ApplicationRunner {

    private final BookService bookService;

    public AppRunner(BookService bookService) {
        this.bookService = bookService;
    }

    @Override
    public void run(ApplicationArguments args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Book CRUD Console ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("0. Exit");
            System.out.print("Choice: ");

            while (!sc.hasNextInt()) {
                System.out.print("Enter valid choice: ");
                sc.next(); // discard invalid input
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();

                    double price = 0;
                    while (true) {
                        System.out.print("Price: ");
                        try {
                            price = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price. Try again.");
                        }
                    }

                    int stock = 0;
                    while (true) {
                        System.out.print("Stock: ");
                        try {
                            stock = Integer.parseInt(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid stock. Try again.");
                        }
                    }

                    Book book = Book.builder()
                            .title(title)
                            .author(author)
                            .isbn(isbn)
                            .price(price)
                            .stock(stock)
                            .build();
                    bookService.save(book);
                    System.out.println("✅ Book added.");
                }

                case 2 -> {
                    System.out.println("📚 All Books:");
                    bookService.findAll().forEach(System.out::println);
                }

                case 3 -> {
                    System.out.print("Enter ID to update: ");
                    long id = sc.nextLong();
                    sc.nextLine(); // consume newline

                    System.out.print("New Title: ");
                    String title = sc.nextLine();

                    System.out.print("New Author: ");
                    String author = sc.nextLine();

                    System.out.print("New ISBN: ");
                    String isbn = sc.nextLine();

                    double price = 0;
                    while (true) {
                        System.out.print("New Price: ");
                        try {
                            price = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid price.");
                        }
                    }

                    int stock = 0;
                    while (true) {
                        System.out.print("New Stock: ");
                        try {
                            stock = Integer.parseInt(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Invalid stock.");
                        }
                    }

                    Book updated = bookService.updateBook(id, Book.builder()
                            .id(id)
                            .title(title)
                            .author(author)
                            .isbn(isbn)
                            .price(price)
                            .stock(stock)
                            .build());

                    if (updated != null)
                        System.out.println("✅ Updated.");
                    else
                        System.out.println("❌ Book not found.");
                }

                case 4 -> {
                    System.out.print("Enter ID to delete: ");
                    long id = sc.nextLong();
                    sc.nextLine(); // consume newline
                    bookService.deleteById(id);
                    System.out.println("🗑️ Deleted.");
                }

                case 0 -> System.out.println("👋 Exiting...");

                default -> System.out.println("⚠️ Invalid choice!");
            }

        } while (choice != 0);

        sc.close();
    }
}
