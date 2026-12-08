package youcode.ma.SkillCheckAI.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import youcode.ma.SkillCheckAI.dto.requests.FormateurRequest;
import youcode.ma.SkillCheckAI.dto.responses.FormateurResponse;

public interface FormateurService {

    FormateurResponse create(FormateurRequest request);

    Page<FormateurResponse> findAll(String search, String specialite, Pageable pageable);

    FormateurResponse findById(Long id);

    FormateurResponse update(Long id, FormateurRequest request);

    FormateurResponse partialUpdate(Long id, FormateurRequest request);

    FormateurResponse delete(Long id);
}
