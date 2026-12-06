package youcode.ma.SkillCheckAI.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.requests.ForgotPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.RefreshTokenRequest;
import youcode.ma.SkillCheckAI.dto.requests.ResetPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.VerifyEmailRequest;
import youcode.ma.SkillCheckAI.dto.requests.ResendVerificationRequest;
import youcode.ma.SkillCheckAI.dto.responses.ForgotPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;
import youcode.ma.SkillCheckAI.dto.responses.LogoutResponse;
import youcode.ma.SkillCheckAI.dto.responses.RefreshTokenResponse;
import youcode.ma.SkillCheckAI.dto.responses.ResetPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.VerifyEmailResponse;
import youcode.ma.SkillCheckAI.dto.responses.ResendVerificationResponse;
import youcode.ma.SkillCheckAI.dto.responses.ValidateTokenResponse;
import youcode.ma.SkillCheckAI.services.AuthService;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
@Tag(name = "Authentification", description = "Authentification et gestion des tokens")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Authentifier un utilisateur et générer un token JWT")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PostMapping("/logout")
    @Operation(summary = "Déconnecter un utilisateur et révoquer son refresh token")
    public LogoutResponse logout(
            @RequestHeader(value = "Authorization", required = false) String authorization
    ) {
        return authService.logout(authorization);
    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Renouveler l'access token")
    public RefreshTokenResponse refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        return authService.refreshToken(request);
    }

    @PostMapping("/forgot-password")
    @Operation(summary = "Demander la réinitialisation du mot de passe")
    public ForgotPasswordResponse forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request
    ) {
        return authService.forgotPassword(request);
    }

    @PostMapping("/reset-password")
    @Operation(summary = "Réinitialiser le mot de passe")
    public ResetPasswordResponse resetPassword(
            @Valid @RequestBody ResetPasswordRequest request
    ) {
        return authService.resetPassword(request);
    }

    @PostMapping("/verify-email")
    @Operation(summary = "Vérifier l'adresse e-mail")
    public VerifyEmailResponse verifyEmail(
            @Valid @RequestBody VerifyEmailRequest request
    ) {
        return authService.verifyEmail(request);
    }

    @PostMapping("/resend-verification")
    @Operation(summary = "Renvoyer le lien de vérification")
    public ResendVerificationResponse resendVerification(
            @Valid @RequestBody ResendVerificationRequest request
    ) {
        return authService.resendVerification(request);
    }

    @GetMapping("/validate-token")
    @Operation(summary = "Vérifier la validité du token JWT")
    public ValidateTokenResponse validateToken(
            @RequestHeader("Authorization") String authorization
    ) {
        return authService.validateToken(authorization);
    }
}
