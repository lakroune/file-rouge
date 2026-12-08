package youcode.ma.SkillCheckAI.repositories;

import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.JpaRepository;
import youcode.ma.SkillCheckAI.entities.Apprenant;

public interface ApprenantRepository extends JpaRepository<Apprenant, Long>, JpaSpecificationExecutor<Apprenant> {
}
