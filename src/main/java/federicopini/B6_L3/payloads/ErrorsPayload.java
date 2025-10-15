package federicopini.B6_L3.payloads;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ErrorsPayload {
private String message;
private LocalDateTime timestamp;
}
