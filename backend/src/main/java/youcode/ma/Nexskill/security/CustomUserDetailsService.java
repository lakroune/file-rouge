package youcode.ma.Nexskill.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import youcode.ma.Nexskill.entities.Admin;
import youcode.ma.Nexskill.entities.Apprenant;
import youcode.ma.Nexskill.entities.Formateur;
import youcode.ma.Nexskill.entities.Utilisateur;
import youcode.ma.Nexskill.repositories.UtilisateurRepository;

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
