package org.dz2;

import jakarta.persistence.*;

import java.util.List;

public class PersonDAO {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("personPU");

    public void addPerson(Person person) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        em.persist(person);
        tx.commit();

        em.close();
    }

    public void updatePerson(Long id, String newName, int newAge) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Person person = em.find(Person.class, id);
        if (person != null) {
            person.setName(newName);
            person.setAge(newAge);
        }
        tx.commit();

        em.close();
    }

    public void deletePerson(Long id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Person person = em.find(Person.class, id);
        if (person != null) {
            em.remove(person);
        }
        tx.commit();

        em.close();
    }

    public void close() {
        emf.close();
    }

    public Person getPersonById(Long id) {
        EntityManager em = emf.createEntityManager();
        Person person = em.find(Person.class, id);
        em.close();
        return person;
    }

    public List<Person> getAllPersons() {
        EntityManager em = emf.createEntityManager();
        List<Person> people = em.createQuery("SELECT p FROM Person p", Person.class).getResultList();
        em.close();
        return people;
    }

}
