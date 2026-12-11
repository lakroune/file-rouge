package youcode.ma.Nexskill.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import youcode.ma.Nexskill.entities.Admin;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
