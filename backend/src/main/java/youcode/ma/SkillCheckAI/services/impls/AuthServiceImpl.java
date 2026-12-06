package youcode.ma.SkillCheckAI.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.requests.ForgotPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.RefreshTokenRequest;
import youcode.ma.SkillCheckAI.dto.requests.ResetPasswordRequest;
import youcode.ma.SkillCheckAI.dto.requests.VerifyEmailRequest;
import youcode.ma.SkillCheckAI.dto.requests.ResendVerificationRequest;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;
import youcode.ma.SkillCheckAI.dto.responses.ForgotPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.LogoutResponse;
import youcode.ma.SkillCheckAI.dto.responses.RefreshTokenResponse;
import youcode.ma.SkillCheckAI.dto.responses.ResetPasswordResponse;
import youcode.ma.SkillCheckAI.dto.responses.VerifyEmailResponse;
import youcode.ma.SkillCheckAI.dto.responses.ResendVerificationResponse;
import youcode.ma.SkillCheckAI.dto.responses.ValidateTokenResponse;
import youcode.ma.SkillCheckAI.dto.responses.UtilisateurResponse;
import youcode.ma.SkillCheckAI.entities.Utilisateur;
import youcode.ma.SkillCheckAI.mappers.UtilisateurMapper;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.services.AuthService;
import youcode.ma.SkillCheckAI.security.JwtService;
import youcode.ma.SkillCheckAI.exceptions.BadRequestException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UtilisateurRepository utilisateurRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Utilisateur utilisateur = utilisateurRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Utilisateur introuvable avec l'adresse e-mail : " + authentication.getName()
                ));

        UtilisateurResponse utilisateurResponse = UtilisateurMapper.toResponse(utilisateur);
        return new LoginResponse(
                utilisateurResponse,
                jwtService.generateToken(authentication),
                jwtService.generateRefreshToken(authentication)
        );
    }

    @Override
    public ForgotPasswordResponse forgotPassword(ForgotPasswordRequest request) {
        utilisateurRepository.findByEmail(request.getEmail());

        return new ForgotPasswordResponse(
                "Si cette adresse existe, un lien de réinitialisation sera envoyé"
        );
    }

    @Override
    public RefreshTokenResponse refreshToken(RefreshTokenRequest request) {
        try {
            var jwt = jwtService.decode(request.getRefreshToken());
            if (!"refresh".equals(jwt.getClaimAsString("type"))) {
                throw new BadRequestException("Invalid refresh token");
            }

            List<String> roles = jwt.getClaimAsStringList("roles");
            Authentication authentication = new UsernamePasswordAuthenticationToken(
                    jwt.getSubject(),
                    null,
                    roles == null
                            ? List.of()
                            : roles.stream().map(SimpleGrantedAuthority::new).toList()
            );

            return new RefreshTokenResponse(jwtService.generateToken(authentication));
        } catch (BadRequestException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new BadRequestException("Invalid or expired refresh token");
        }
    }

    @Override
    public ResetPasswordResponse resetPassword(ResetPasswordRequest request) {
        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new BadRequestException("Passwords do not match");
        }

        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid password reset request"));

        utilisateur.setPassword(passwordEncoder.encode(request.getNewPassword()));
        utilisateurRepository.save(utilisateur);

        return new ResetPasswordResponse("Mot de passe réinitialisé avec succès");
    }

    @Override
    public VerifyEmailResponse verifyEmail(VerifyEmailRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid email verification request"));

        utilisateur.setEmailVerified(true);
        utilisateurRepository.save(utilisateur);

        return new VerifyEmailResponse("Adresse e-mail vérifiée avec succès");
    }

    @Override
    public ResendVerificationResponse resendVerification(ResendVerificationRequest request) {
        utilisateurRepository.findByEmail(request.getEmail());

        return new ResendVerificationResponse(
                "Si cette adresse existe, un nouveau lien de vérification sera envoyé"
        );
    }

    @Override
    public ValidateTokenResponse validateToken(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new BadRequestException("Authorization Bearer token is required");
        }

        try {
            var jwt = jwtService.decode(authorization.substring(7));
            if (!"access".equals(jwt.getClaimAsString("type"))) {
                throw new BadRequestException("Only access tokens can be validated");
            }

            return new ValidateTokenResponse(
                    true,
                    jwt.getSubject(),
                    jwt.getExpiresAt(),
                    "Token is valid"
            );
        } catch (BadRequestException exception) {
            throw exception;
        } catch (RuntimeException exception) {
            throw new BadRequestException("Invalid or expired token");
        }
    }

    @Override
    public LogoutResponse logout(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new BadRequestException("Authorization Bearer token is required");
        }

        return new LogoutResponse("Déconnexion réussie");
    }
}
