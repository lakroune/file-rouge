package youcode.ma.SkillCheckAI.services;

import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;
import youcode.ma.SkillCheckAI.dto.responses.LogoutResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    LogoutResponse logout(String authorization);
}
