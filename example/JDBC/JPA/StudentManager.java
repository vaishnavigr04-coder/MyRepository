package org.example.JDBC.JPA;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class StudentManager {
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("details");
    static EntityManager em = emf.createEntityManager();
    public void AddStudent(Student s) {
        try {

            em.getTransaction().begin();
            em.persist(s);
            em.getTransaction().commit();
            em.close();
            System.out.println("Student Details Added Successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void removeStudent(int primaryKey){
        em.getTransaction().begin();
        Student s = em.find(Student.class,primaryKey);
        em.remove(s);
        em.getTransaction().commit();
        em.close();
        System.out.println("Student Details Removed Successfully!");
    }
    static public void update(int primaryKey,int marks){
        em.getTransaction().begin();
        Student s = em.find(Student.class,primaryKey);
        s.setMarks(marks);
        em.merge(s);
        em.getTransaction().commit();
        em.close();
    }
}
