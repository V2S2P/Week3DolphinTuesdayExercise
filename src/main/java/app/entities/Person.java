package app.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;

    // Relationer 1:1

    @OneToOne(mappedBy="person", cascade = CascadeType.ALL)
    private PersonDetail personDetail;

    public Person(String name) {
        this.name = name;
    }

    // Bi-directional update

    public void addPersonDetail(PersonDetail personDetail) {
        this.personDetail = personDetail;
        if (personDetail != null) {
            personDetail.setPerson(this);
        }
    }

    // Relation 1:M

    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    private Set<Fee> fees = new HashSet<>();

    public void addFee(Fee fee) {
        this.fees.add(fee);
        if (fee != null) {
            fee.setPerson(this);
        }
    }

    // Relation 1:M
    @OneToMany(mappedBy = "person", cascade = CascadeType.ALL)
    private Set<PersonEvent> events = new HashSet<>();

    public void addEvent(Person person, Event event, LocalDate signupDate, int eventFee) {
        PersonEvent personEvent = new PersonEvent(person, event, signupDate, eventFee);
        this.events.add(personEvent);
    }

    // Relation 1:M
    @OneToMany(mappedBy = "person",cascade = CascadeType.ALL)
    private Set<Note> notes = new HashSet<>();

    public void addNote(Note note) {
        this.notes.add(note);
        if (note != null) {
            note.setPerson(this); //Sets the Note class's Person field to be "this" person(IE the current person object you're working on)
        }
    }
}
