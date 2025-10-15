package federicopini.B6_L3.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@ToString
public class Autore {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id;
    private String nome;
    private String cognome;
    private String email;
    private LocalDate dataDiNascita;
    @Column(name = "avatar_url")
    private String avatar;

    public Autore( LocalDate dataDiNascita, String email, String cognome, String nome) {
        this.avatar = "https://ui-avatars.com/api/?name="+nome+cognome;
        this.dataDiNascita = dataDiNascita;
        this.email = email;
        this.cognome = cognome;
        this.nome = nome;

    }
}
