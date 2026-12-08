package youcode.ma.SkillCheckAI.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import youcode.ma.SkillCheckAI.entities.Formateur;

public interface FormateurRepository extends JpaRepository<Formateur, Long>, JpaSpecificationExecutor<Formateur> {
}
