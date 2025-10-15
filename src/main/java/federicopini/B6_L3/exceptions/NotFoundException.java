package federicopini.B6_L3.exceptions;

import java.util.UUID;

public class NotFoundException extends RuntimeException {
    public NotFoundException(UUID id) {
        super("Nessun record trovato con id "+id);
    }
}
