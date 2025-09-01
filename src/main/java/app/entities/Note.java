package app.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

@Entity
public class Note {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String note;
    private LocalDate createdDate;

    @ManyToOne
    private Person person;

    public Note(String note, LocalDate createdDate) {
        this.note = note;
        this.createdDate = createdDate;
    }
}
