package federicopini.B6_L3.payloads;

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
    private String nome;
    private String cognome;
    private String email;
}
