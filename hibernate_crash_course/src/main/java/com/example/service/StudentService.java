package com.example.service;

import com.example.entity.Student;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;

public class StudentService {

    private final SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

    // Save student
    public void saveStudent(Student student) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(student);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Get by ID
    public Student getById(long studentId) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Student.class, studentId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Update student
    public Student updateStudent(long studentId, Student student) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();

            Student oldStudent = session.get(Student.class, studentId);

            if (oldStudent != null) {
                oldStudent.setName(student.getName());
                oldStudent.setFathername(student.getFathername());
                oldStudent.setPhone(student.getPhone());
                oldStudent.setCollege(student.getCollege());
                oldStudent = session.merge(oldStudent);
            }

            tx.commit();
            return oldStudent;
        }
    }

    // Delete student
    public void deleteStudent(long studentId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = session.get(Student.class, studentId);
            if (student != null) {
                session.remove(student);
            }
            tx.commit();
        }
    }

    // Get all students using HQL
    public List<Student> getAllStudentsHQL() {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Student";  // Class name, not table name
            Query<Student> query = session.createQuery(hql, Student.class);
            return query.list();
        }
    }

    // Get student by name
    public Student getStudentByNameHQL(String name) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Student WHERE name = :studentName";
            Query<Student> query = session.createQuery(hql, Student.class);
            query.setParameter("studentName", name);
            return query.uniqueResult();
        }
    }

    // Get students of same college (Criteria API)
    public List<Student> getStudentByCriteria(String college) {
        try (Session session = sessionFactory.openSession()) {
            HibernateCriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Student> cq = cb.createQuery(Student.class);
            Root<Student> root = cq.from(Student.class);
            cq.select(root).where(cb.equal(root.get("college"), college));
            return session.createQuery(cq).getResultList();
        }
    }

    // Get students with pagination
    public List<Student> getStudentWithPagination(int pageNo, int pageSize) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Student";
            Query<Student> query = session.createQuery(hql, Student.class);
            query.setFirstResult((pageNo - 1) * pageSize);
            query.setMaxResults(pageSize);
            return query.list();
        }
    }
}
