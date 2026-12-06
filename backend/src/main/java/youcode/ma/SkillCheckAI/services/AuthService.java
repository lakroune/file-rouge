package youcode.ma.SkillCheckAI.services;

import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}
