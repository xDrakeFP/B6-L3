package federicopini.B6_L3.entities;

import jakarta.persistence.*;
import lombok.*;
import java.util.UUID;

@Getter
@Setter
@ToString
@Entity
@Table(name = "blogs")
@NoArgsConstructor
public class Blog {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private UUID id;
    private String categoria;
    private String titolo;
    private String cover;
    private String contenuto;

    @Column(name ="tempo_di_lettura")
    private int tempoDiLettura;

    @ManyToOne
    private Autore autore;

    public Blog (String categoria,String titolo,String contenuto, int tempo,Autore autore){
        this.categoria = categoria;
        this.titolo = titolo;
        this.contenuto = contenuto;
        this.tempoDiLettura = tempo;
        this.cover = "https://fastly.picsum.photos/id/234/200/300.jpg?hmac=KD9xFDCez7-lqgcMm-EEi7BtpClIdCzJS6YvFVyLiDs";
        this.autore = autore;
    }

}
