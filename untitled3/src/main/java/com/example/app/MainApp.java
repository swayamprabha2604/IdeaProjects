package com.example.app;

import com.example.dao.StudentDAO;
import com.example.model.Student;

import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Student Menu ===");
            System.out.println("1. Register Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int opt = sc.nextInt();
            sc.nextLine();

            switch (opt) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    dao.addStudent(new Student(name, age));
                    break;
                case 2:
                    List<Student> list = dao.getAllStudents();
                    list.forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Enter ID to update: ");
                    int idU = sc.nextInt(); sc.nextLine();
                    System.out.print("New name: ");
                    String newName = sc.nextLine();
                    System.out.print("New age: ");
                    int newAge = sc.nextInt(); sc.nextLine();
                    dao.updateStudent(idU, newName, newAge);
                    break;
                case 4:
                    System.out.print("Enter ID to delete: ");
                    int idD = sc.nextInt(); sc.nextLine();
                    dao.deleteStudent(idD);
                    break;
                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
