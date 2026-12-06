package youcode.ma.SkillCheckAI.services;

import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.requests.ForgotPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.RefreshTokenRequest;
import youcode.ma.SkillCheckAI.dto.requests.ResetPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.VerifyEmailRequest;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;
import youcode.ma.SkillCheckAI.dto.responses.ForgotPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.LogoutResponse;
import youcode.ma.SkillCheckAI.dto.responses.RefreshTokenResponse;
import youcode.ma.SkillCheckAI.dto.responses.ResetPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.VerifyEmailResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    ForgotPasswordResponse forgotPassword(ForgotPasswordRequest request);

    RefreshTokenResponse refreshToken(RefreshTokenRequest request);

    ResetPasswordResponse resetPassword(ResetPasswordRequest request);

    VerifyEmailResponse verifyEmail(VerifyEmailRequest request);

    LogoutResponse logout(String authorization);
}
