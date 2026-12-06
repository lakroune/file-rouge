package youcode.ma.SkillCheckAI.services;

import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.responses.UtilisateurResponse;

public interface AuthService {

    UtilisateurResponse login(LoginRequest request);
}
