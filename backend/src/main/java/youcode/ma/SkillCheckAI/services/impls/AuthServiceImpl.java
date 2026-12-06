package youcode.ma.SkillCheckAI.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.dto.requests.LoginRequest;
import youcode.ma.SkillCheckAI.dto.responses.LoginResponse;
import youcode.ma.SkillCheckAI.dto.responses.LogoutResponse;
import youcode.ma.SkillCheckAI.dto.responses.UtilisateurResponse;
import youcode.ma.SkillCheckAI.entities.Utilisateur;
import youcode.ma.SkillCheckAI.mappers.UtilisateurMapper;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.services.AuthService;
import youcode.ma.SkillCheckAI.security.JwtService;
import youcode.ma.SkillCheckAI.exceptions.BadRequestException;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UtilisateurRepository utilisateurRepository;
    private final JwtService jwtService;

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
        return new LoginResponse(utilisateurResponse, jwtService.generateToken(authentication));
    }

    @Override
    public LogoutResponse logout(String authorization) {
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            throw new BadRequestException("Authorization Bearer token is required");
        }

        return new LogoutResponse("Déconnexion réussie");
    }
}
