package youcode.ma.SkillCheckAI.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.dto.requests.FormateurRequest;
import youcode.ma.SkillCheckAI.dto.responses.FormateurResponse;
import youcode.ma.SkillCheckAI.entities.Formateur;
import youcode.ma.SkillCheckAI.exceptions.ConflictException;
import youcode.ma.SkillCheckAI.mappers.FormateurMapper;
import youcode.ma.SkillCheckAI.repositories.FormateurRepository;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.services.FormateurService;

@Service
@RequiredArgsConstructor
public class FormateurServiceImpl implements FormateurService {

    private final FormateurRepository formateurRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public FormateurResponse create(FormateurRequest request) {
        if (utilisateurRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
        }

        Formateur formateur = FormateurMapper.toEntity(request);
        formateur.setPassword(passwordEncoder.encode(request.getPassword()));
        return FormateurMapper.toResponse(formateurRepository.save(formateur));
    }
}
