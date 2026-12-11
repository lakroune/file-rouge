package youcode.ma.Nexskill.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import youcode.ma.Nexskill.entities.Utilisateur;

import java.util.Optional;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {

    Optional<Utilisateur> findByEmail(String email);
}
