package federicopini.B6_L3.repos;

import federicopini.B6_L3.entities.Autore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface AutoreRepo extends JpaRepository<Autore, UUID> {
    Optional<Autore> findByEmail(String email);
}
