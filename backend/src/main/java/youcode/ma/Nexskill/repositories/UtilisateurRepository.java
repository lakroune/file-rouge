package youcode.ma.Nexskill.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import youcode.ma.Nexskill.entities.Utilisateur;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
}
