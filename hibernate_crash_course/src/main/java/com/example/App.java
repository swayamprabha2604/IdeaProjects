package com.example;

import com.example.entity.Certificate;
import com.example.entity.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("We are learning Hibernate here");

        // Create Student
        Student student = new Student();
        student.setName("Himanshu Selokar");
        student.setCollege("Dr. D Y Patil College of Engg and Innovation Talegaon Pune");
        student.setFathername("Prashant Selokar");
        student.setPhone("8790589753");
        student.setActive(true);
        student.setAbout("I am an MBA student");

        Student student2 = new Student();
        student.setName("swayamprabha");
        student.setCollege("Dr. D Y Patil College of Engg and Innovation Talegaon Pune");
        student.setFathername("vikram Shinde");
        student.setPhone("8767589753");
        student.setActive(true);
        student.setAbout("I am an Engineering student");


        // First Certificate
        Certificate certificate1 = new Certificate();
        certificate1.setTittle("Java Certification");
        certificate1.setAbout("This is Java Certification");
        certificate1.setLink("link1");
        certificate1.setStudent(student);

        // Second Certificate
        Certificate certificate2 = new Certificate();
        certificate2.setTittle("Python Certification");
        certificate2.setAbout("This is Python Certification");
        certificate2.setLink("link2");
        certificate2.setStudent(student2);

        // Add certificates to student
        student.getCertificates().add(certificate1);
        student.getCertificates().add(certificate2);

        // Hibernate Session
        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();
        Session session = sessionFactory.openSession();

        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            session.persist(student); // Will cascade certificates

            transaction.commit();

            System.out.println("Student and certificates saved successfully!");
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
