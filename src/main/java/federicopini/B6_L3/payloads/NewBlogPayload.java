package federicopini.B6_L3.payloads;

import federicopini.B6_L3.entities.Autore;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@ToString
public class NewBlogPayload {
    @NotBlank(message = "La categoria non può essere vuota")
    private String categoria;
    @NotBlank(message = "Il titolo non può essere vuoto")
    private String titolo;
    @NotBlank(message = "Il contenuto non può essere vuoto")
    private String contenuto;
    @Min(value = 1, message = "Il tempo di lettura deve essere almeno 1 minuto")
    private int tempoDiLettura;
    @NotNull(message = "Non puoi creare un nuovo blog senza inserire un autore (ID)")
    private UUID idAutore;

}