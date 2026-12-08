package youcode.ma.SkillCheckAI.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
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
import youcode.ma.SkillCheckAI.enums.Niveau;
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
    public Page<ApprenantResponse> findAll(
            String search,
            Niveau niveau,
            Long promotionId,
            Pageable pageable
    ) {
        String keyword = search == null ? "" : search.trim().toLowerCase();
        Specification<Apprenant> specification = (root, query, builder) -> builder.conjunction();

        if (!keyword.isBlank()) {
            String pattern = "%" + keyword + "%";
            specification = specification.and((root, query, builder) -> builder.or(
                    builder.like(builder.lower(root.get("nom")), pattern),
                    builder.like(builder.lower(root.get("prenom")), pattern),
                    builder.like(builder.lower(root.get("email")), pattern),
                    builder.like(builder.lower(root.get("matricule")), pattern)
            ));
        }

        if (niveau != null) {
            specification = specification.and((root, query, builder) ->
                    builder.equal(root.get("niveau"), niveau));
        }

        if (promotionId != null) {
            specification = specification.and((root, query, builder) ->
                    builder.equal(root.get("promotion").get("id"), promotionId));
        }

        return apprenantRepository.findAll(specification, pageable).map(ApprenantMapper::toResponse);
    }

    @Override
    public ApprenantResponse findById(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        return ApprenantMapper.toResponse(apprenant);
    }
}
