package youcode.ma.SkillCheckAI.services;

import java.util.List;

import youcode.ma.SkillCheckAI.dto.requests.ApprenantRequest;
import youcode.ma.SkillCheckAI.dto.responses.ApprenantResponse;
import youcode.ma.SkillCheckAI.entities.Apprenant;

public interface ApprenantService {

    ApprenantResponse create(ApprenantRequest request);

    List<Apprenant> findAll();
}
