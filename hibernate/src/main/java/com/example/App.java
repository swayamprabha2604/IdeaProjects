package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
        // Create a Configuration instance & configure it
        Configuration con = new Configuration()
                .configure("hibernate.cfg.xml")  // looks for hibernate.cfg.xml in resources
                .addAnnotatedClass(Student.class);

        // Build SessionFactory
        SessionFactory sf = con.buildSessionFactory();

        // Open session
        Session session = sf.openSession();

        try {
            // Begin transaction
            session.beginTransaction();

            // Create Student object
            /*Student s1 = new Student();
            s1.setAid(101);
            s1.setName("Swayamprabha");
            s1.setColor("Blue");

            // Save the object
            session.save(s1);*/

            // Commit transaction
            session.getTransaction().commit();

            Session newSession = sf.openSession();
            newSession.beginTransaction();

            System.out.println("Student saved successfully!");

            Student fetchedStudent = newSession.get(Student.class,101);
            System.out.println("fetched student:"+fetchedStudent);
        } finally {
            session.close();
            sf.close();
        }
    }
}
