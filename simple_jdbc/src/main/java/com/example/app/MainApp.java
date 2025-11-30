package com.example.app;

import com.example.dao.UserDAO;
import com.example.model.User;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UserDAO dao = new UserDAO();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Update Password");
            System.out.println("4. Delete User");
            System.out.println("5. Show All Users");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Username: ");
                    String u = sc.nextLine();
                    System.out.print("Password: ");
                    String p = sc.nextLine();
                    System.out.print("Email: ");
                    String e = sc.nextLine();
                    boolean registered = dao.register(new User(u, p, e));
                    System.out.println(registered ? "User Registered!" : "Registration Failed.");
                    break;

                case 2:
                    System.out.print("Username: ");
                    String lu = sc.nextLine();
                    System.out.print("Password: ");
                    String lp = sc.nextLine();
                    User user = dao.login(lu, lp);
                    System.out.println(user != null ? "Login Success: " + user : "Invalid credentials.");
                    break;

                case 3:
                    System.out.print("Username: ");
                    String upUser = sc.nextLine();
                    System.out.print("New Password: ");
                    String newPass = sc.nextLine();
                    boolean updated = dao.updatePassword(upUser, newPass);
                    System.out.println(updated ? "Password Updated." : "Update Failed.");
                    break;

                case 4:
                    System.out.print("Username to delete: ");
                    String delUser = sc.nextLine();
                    boolean deleted = dao.deleteUser(delUser);
                    System.out.println(deleted ? "User Deleted." : "Delete Failed.");
                    break;

                case 5:
                    List<User> users = dao.getAllUsers();
                    System.out.println("\n---- All Users ----");
                    users.forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
