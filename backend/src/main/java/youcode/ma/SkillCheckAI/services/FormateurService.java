package youcode.ma.SkillCheckAI.services;

import youcode.ma.SkillCheckAI.dto.requests.FormateurRequest;
import youcode.ma.SkillCheckAI.dto.responses.FormateurResponse;

public interface FormateurService {

    FormateurResponse create(FormateurRequest request);
}
