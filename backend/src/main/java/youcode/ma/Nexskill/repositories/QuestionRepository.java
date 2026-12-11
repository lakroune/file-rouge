package youcode.ma.Nexskill.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import youcode.ma.Nexskill.entities.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
