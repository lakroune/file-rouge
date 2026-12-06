package youcode.ma.SkillCheckAI.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.entities.Admin;
import youcode.ma.SkillCheckAI.entities.Apprenant;
import youcode.ma.SkillCheckAI.entities.Formateur;
import youcode.ma.SkillCheckAI.entities.Utilisateur;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "Utilisateur introuvable avec l'adresse e-mail : " + email
                ));

        return User.withUsername(utilisateur.getEmail())
                .password(utilisateur.getPassword())
                .roles(resolveRole(utilisateur))
                .build();
    }

    private String resolveRole(Utilisateur utilisateur) {
        if (utilisateur instanceof Admin) {
            return "ADMIN";
        }
        if (utilisateur instanceof Apprenant) {
            return "APPRENANT";
        }
        if (utilisateur instanceof Formateur) {
            return "FORMATEUR";
        }
        return "USER";
    }
}
