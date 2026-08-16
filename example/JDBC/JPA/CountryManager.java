package org.example.JDBC.JPA;

import jakarta.persistence.*;

import java.util.List;

public class CountryManager {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("details");
    private static final EntityManager em = emf.createEntityManager();
    public void AllCountries(){
        em.getTransaction().begin();
        TypedQuery<Countries> q = em.createQuery("select c from Countries c",Countries.class);
        List<Countries> list = q.getResultList();
        for(Countries c : list){
            System.out.println(c.name);
        }
        em.getTransaction().commit();
        em.close();
    }
    public void getDetails(int primaryKey){
        em.getTransaction().begin();
        Countries c = em.find(Countries.class,primaryKey);
        System.out.println(c.getID());
        System.out.println(c.getName());
        System.out.println(c.getContinent());
        em.getTransaction().commit();
        em.close();
    }
    public void setName(int primaryKey,String newName){
        em.getTransaction().begin();
        Countries c = em.find(Countries.class,primaryKey);
        c.setName(newName);
        System.out.println("New Name: "+c.getName());
        em.getTransaction().commit();
        em.close();
    }
    public void AddCountry(Countries c){
        em.getTransaction().begin();
        em.persist(c);
        System.out.println("New Country Added: "+c.getName());
        em.getTransaction().commit();
    }
    public void setContinent(int primaryKey,String newContinent){
        em.getTransaction().begin();
        Countries c = em.find(Countries.class,primaryKey);
        c.setContinent(newContinent);
        System.out.println("New Name: "+c.getContinent());
        em.getTransaction().commit();
        em.close();
    }
    public void removeCountry(int primaryKey){
        em.getTransaction().begin();
        Countries c = em.find(Countries.class,primaryKey);
        String name = c.name;
        em.remove(c);
        System.out.println("Removed: "+name);
        em.getTransaction().commit();
        em.close();
    }
}
