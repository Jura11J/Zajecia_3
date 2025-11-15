package org.example;
import jakarta.persistence.*;
import model.User;

import java.util.List;

public class Main {

    public static void main(String[] args) {


        EntityManagerFactory emf = Persistence.createEntityManagerFactory("usersPU");
        EntityManager em = emf.createEntityManager();

        try {

            List<User> firstTwo = em.createQuery(
                            "SELECT u FROM User u ORDER BY u.id", User.class)
                    .setMaxResults(2)
                    .getResultList();

            System.out.println("=== Pierwszych 2 użytkowników ===");
            firstTwo.forEach(System.out::println);


            String emailToFind = "test@example.com";

            try {
                User found = em.createQuery(
                                "SELECT u FROM User u WHERE u.email = :email", User.class)
                        .setParameter("email", emailToFind)
                        .getSingleResult();

                System.out.println("\n=== Użytkownik znaleziony po emailu ===");
                System.out.println(found);

            } catch (NoResultException e) {
                System.out.println("\nBrak użytkownika o emailu: " + emailToFind);
            }


            em.getTransaction().begin();

            User newUser = new User();
            newUser.setFirstName("Jan");
            newUser.setLastName("Kowalski");
            newUser.setEmail("jan.kowalski@example.com");

            em.persist(newUser);

            em.getTransaction().commit();

            System.out.println("\n=== Dodano nowego użytkownika ===");
            System.out.println(newUser);

        } finally {
            em.close();
            emf.close();
        }
    }
}
