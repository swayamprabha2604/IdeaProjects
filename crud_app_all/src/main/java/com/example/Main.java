package com.example;

import com.example.config.DatabaseConfig;
import com.example.view.StudentView;

public class Main {
    public static void main(String[] args) {
        DatabaseConfig.initializeDatabase();
        StudentView view = new StudentView();
        view.displayMenu();
    }
}

