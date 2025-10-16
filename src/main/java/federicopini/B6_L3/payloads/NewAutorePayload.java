package federicopini.B6_L3.payloads;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@AllArgsConstructor
@Setter
@Getter
@ToString
public class NewAutorePayload {
    @NotBlank(message = "Il nome non può essere vuoto")
    private String nome;
    @NotBlank(message = "Il cognome non può essere vuoto")
    private String cognome;
    @Email(message = "Email non valida")
    @NotBlank(message = "Il nome non può essere vuoto")
    private String email;
}
