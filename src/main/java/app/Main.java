package app;

import app.config.HibernateConfig;
import app.entities.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactoryConfig("dolphin");
        try(EntityManager em = emf.createEntityManager()) {

            Person person = new Person("Valdemar");
            Person person2 = new Person("Oliver");
            PersonDetail personDetail = new PersonDetail("Algade 3",4300,"Holbæk",45);
            PersonDetail personDetail2 = new PersonDetail("Algade 3", 4300, "Holbæk", 50);

            person.addPersonDetail(personDetail);
            person2.addPersonDetail(personDetail2);

            Fee fee = new Fee(200, LocalDate.now());
            Fee fee2 = new Fee(200, LocalDate.now());
            person.addFee(fee);
            person2.addFee(fee2);

            Event event = new Event("DM", LocalDate.now());
            person.addEvent(person, event, LocalDate.now(), 250);
            person2.addEvent(person, event, LocalDate.now(), 250);

            Note note = new Note("Er meget langsom", LocalDate.now());
            Note note2 = new Note("Er meget hurtig", LocalDate.now());
            person.addNote(note);
            person2.addNote(note2);

            em.getTransaction().begin();
            em.persist(person);
            em.persist(person2);
            em.persist(event);
            em.persist(note);
            em.persist(note2);
            em.getTransaction().commit();
        }
    }
}