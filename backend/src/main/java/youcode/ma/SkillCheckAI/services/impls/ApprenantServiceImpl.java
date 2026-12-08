package youcode.ma.SkillCheckAI.services.impls;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.dto.requests.ApprenantRequest;
import youcode.ma.SkillCheckAI.dto.responses.ApprenantResponse;
import youcode.ma.SkillCheckAI.entities.Apprenant;
import youcode.ma.SkillCheckAI.entities.Promotion;
import youcode.ma.SkillCheckAI.exceptions.ConflictException;
import youcode.ma.SkillCheckAI.exceptions.ResourceNotFoundException;
import youcode.ma.SkillCheckAI.mappers.ApprenantMapper;
import youcode.ma.SkillCheckAI.repositories.ApprenantRepository;
import youcode.ma.SkillCheckAI.repositories.PromotionRepository;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.services.ApprenantService;

@Service
@RequiredArgsConstructor
public class ApprenantServiceImpl implements ApprenantService {

    private final ApprenantRepository apprenantRepository;
    private final PromotionRepository promotionRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApprenantResponse create(ApprenantRequest request) {
        if (utilisateurRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
        }

        Promotion promotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Promotion introuvable avec l'identifiant : " + request.getPromotionId()
                ));

        Apprenant apprenant = ApprenantMapper.toEntity(request, promotion);
        apprenant.setPassword(passwordEncoder.encode(request.getPassword()));
        Apprenant savedApprenant = apprenantRepository.save(apprenant);
        promotion.getApprenants().add(savedApprenant);
        return ApprenantMapper.toResponse(savedApprenant);
    }

    @Override
    public List<Apprenant> findAll() {
        return apprenantRepository.findAll();
    }
}
