package app;

import app.config.HibernateConfig;
import app.entities.Event;
import app.entities.Fee;
import app.entities.Person;
import app.entities.PersonDetail;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactoryConfig("dolphin");
        try(EntityManager em = emf.createEntityManager()) {

            Person person = new Person("Valdemar");
            PersonDetail personDetail = new PersonDetail("Algade 3",4300,"Holbæk",45);

            person.addPersonDetail(personDetail);

            Fee fee = new Fee(200, LocalDate.now());
            person.addFee(fee);

            Event event = new Event("DM", LocalDate.now());
            person.addEvent(person, event, LocalDate.now(), 250);

            em.getTransaction().begin();
            em.persist(person);
            em.persist(event);
            em.getTransaction().commit();
        }
    }
}