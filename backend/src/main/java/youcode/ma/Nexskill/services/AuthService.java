package youcode.ma.Nexskill.services;

import youcode.ma.Nexskill.dto.requests.LoginRequest;
import youcode.ma.Nexskill.dto.requests.ForgotPasswordRequest;
import youcode.ma.Nexskill.dto.requests.RefreshTokenRequest;
import youcode.ma.Nexskill.dto.requests.ResetPasswordRequest;
import youcode.ma.Nexskill.dto.requests.VerifyEmailRequest;
import youcode.ma.Nexskill.dto.requests.ResendVerificationRequest;
import youcode.ma.Nexskill.dto.responses.LoginResponse;
import youcode.ma.Nexskill.dto.responses.ForgotPasswordResponse;
import youcode.ma.Nexskill.dto.responses.LogoutResponse;
import youcode.ma.Nexskill.dto.responses.RefreshTokenResponse;
import youcode.ma.Nexskill.dto.responses.ResetPasswordResponse;
import youcode.ma.Nexskill.dto.responses.VerifyEmailResponse;
import youcode.ma.Nexskill.dto.responses.ResendVerificationResponse;
import youcode.ma.Nexskill.dto.responses.ValidateTokenResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);

    ForgotPasswordResponse forgotPassword(ForgotPasswordRequest request);

    RefreshTokenResponse refreshToken(RefreshTokenRequest request);

    ResetPasswordResponse resetPassword(ResetPasswordRequest request);

    VerifyEmailResponse verifyEmail(VerifyEmailRequest request);

    ResendVerificationResponse resendVerification(ResendVerificationRequest request);

    ValidateTokenResponse validateToken(String authorization);

    LogoutResponse logout(String authorization);
}
