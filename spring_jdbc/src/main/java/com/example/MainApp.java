package com.example;

import com.example.config.AppConfig;
import com.example.dao.UserDAO;
import com.example.model.User;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        UserDAO dao = context.getBean(UserDAO.class);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== MENU ======");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Update Password");
            System.out.println("4. Delete User");
            System.out.println("5. Show All Users");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine(); // flush newline

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String uname = sc.nextLine();
                    System.out.print("Enter password: ");
                    String pass = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    User user = new User(uname, pass, email);
                    boolean registered = dao.register(user);
                    System.out.println(registered ? "User Registered!" : "Username already exists.");
                    break;

                case 2:
                    System.out.print("Enter username: ");
                    String loginU = sc.nextLine();
                    System.out.print("Enter password: ");
                    String loginP = sc.nextLine();
                    User loginUser = dao.login(loginU, loginP);
                    System.out.println(loginUser != null ? "Login successful!\n" + loginUser : "Invalid credentials.");
                    break;

                case 3:
                    System.out.print("Enter username to update: ");
                    String u1 = sc.nextLine();
                    System.out.print("Enter new password: ");
                    String newPass = sc.nextLine();
                    boolean updated = dao.updatePassword(u1, newPass);
                    System.out.println(updated ? "Password updated!" : "User not found.");
                    break;

                case 4:
                    System.out.print("Enter username to delete: ");
                    String delU = sc.nextLine();
                    boolean deleted = dao.deleteUser(delU);
                    System.out.println(deleted ? "User deleted!" : "User not found.");
                    break;

                case 5:
                    List<User> all = dao.getAllUsers();
                    System.out.println("---- All Users ----");
                    all.forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    context.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
