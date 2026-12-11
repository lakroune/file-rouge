package youcode.ma.Nexskill.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import youcode.ma.Nexskill.dto.requests.ApprenantRequest;
import youcode.ma.Nexskill.dto.responses.ApprenantResponse;
import youcode.ma.Nexskill.dto.responses.PromotionResponse;
import youcode.ma.Nexskill.entities.Apprenant;
import youcode.ma.Nexskill.entities.Promotion;
import youcode.ma.Nexskill.exceptions.ConflictException;
import youcode.ma.Nexskill.exceptions.BadRequestException;
import youcode.ma.Nexskill.exceptions.ResourceNotFoundException;
import youcode.ma.Nexskill.mappers.ApprenantMapper;
import youcode.ma.Nexskill.mappers.PromotionMapper;
import youcode.ma.Nexskill.repositories.ApprenantRepository;
import youcode.ma.Nexskill.repositories.PromotionRepository;
import youcode.ma.Nexskill.repositories.UtilisateurRepository;
import youcode.ma.Nexskill.enums.Niveau;
import youcode.ma.Nexskill.enums.StatutLivrable;
import youcode.ma.Nexskill.services.ApprenantService;

import java.util.LinkedHashMap;
import java.util.Map;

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

    @Override
    @Transactional
    public ApprenantResponse update(Long id, ApprenantRequest request) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        utilisateurRepository.findByEmail(request.getEmail())
                .filter(utilisateur -> !utilisateur.getId().equals(id))
                .ifPresent(utilisateur -> {
                    throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                });

        Promotion anciennePromotion = apprenant.getPromotion();
        Promotion nouvellePromotion = promotionRepository.findById(request.getPromotionId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Promotion introuvable avec l'identifiant : " + request.getPromotionId()
                ));

        apprenant.setNom(request.getNom());
        apprenant.setPrenom(request.getPrenom());
        apprenant.setEmail(request.getEmail());
        apprenant.setPassword(passwordEncoder.encode(request.getPassword()));
        apprenant.setMatricule(request.getMatricule());
        apprenant.setDateInscription(request.getDateInscription());
        apprenant.setNiveau(request.getNiveau());

        if (anciennePromotion != nouvellePromotion) {
            anciennePromotion.getApprenants().removeIf(existing -> existing.getId().equals(id));
            nouvellePromotion.getApprenants().add(apprenant);
            apprenant.setPromotion(nouvellePromotion);
        }

        return ApprenantMapper.toResponse(apprenantRepository.save(apprenant));
    }

    @Override
    @Transactional
    public ApprenantResponse partialUpdate(Long id, ApprenantRequest request) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        if (hasText(request.getEmail()) && !request.getEmail().equalsIgnoreCase(apprenant.getEmail())) {
            utilisateurRepository.findByEmail(request.getEmail())
                    .ifPresent(utilisateur -> {
                        throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                    });
            apprenant.setEmail(request.getEmail());
        }

        if (hasText(request.getNom())) {
            apprenant.setNom(request.getNom());
        }
        if (hasText(request.getPrenom())) {
            apprenant.setPrenom(request.getPrenom());
        }
        if (hasText(request.getPassword())) {
            apprenant.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (hasText(request.getMatricule())) {
            apprenant.setMatricule(request.getMatricule());
        }
        if (request.getDateInscription() != null) {
            apprenant.setDateInscription(request.getDateInscription());
        }
        if (request.getNiveau() != null) {
            apprenant.setNiveau(request.getNiveau());
        }
        if (request.getPromotionId() != null
                && !request.getPromotionId().equals(apprenant.getPromotion().getId())) {
            Promotion anciennePromotion = apprenant.getPromotion();
            Promotion nouvellePromotion = promotionRepository.findById(request.getPromotionId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Promotion introuvable avec l'identifiant : " + request.getPromotionId()
                    ));
            anciennePromotion.getApprenants().removeIf(existing -> existing.getId().equals(id));
            nouvellePromotion.getApprenants().add(apprenant);
            apprenant.setPromotion(nouvellePromotion);
        }

        return ApprenantMapper.toResponse(apprenantRepository.save(apprenant));
    }

    @Override
    @Transactional
    public ApprenantResponse delete(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        ApprenantResponse response = ApprenantMapper.toResponse(apprenant);
        if (apprenant.getPromotion() != null) {
            apprenant.getPromotion().getApprenants()
                    .removeIf(existing -> existing.getId().equals(id));
        }
        apprenantRepository.delete(apprenant);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public PromotionResponse findPromotion(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        if (apprenant.getPromotion() == null) {
            throw new ResourceNotFoundException(
                    "Aucune promotion n'est associée à l'apprenant avec l'identifiant : " + id
            );
        }

        return PromotionMapper.toResponse(apprenant.getPromotion());
    }

    @Override
    @Transactional
    public ApprenantResponse transferPromotion(Long id, Long promotionId) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));
        Promotion nouvellePromotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Promotion introuvable avec l'identifiant : " + promotionId
                ));

        Promotion anciennePromotion = apprenant.getPromotion();
        if (anciennePromotion == null || !anciennePromotion.getId().equals(promotionId)) {
            if (anciennePromotion != null) {
                anciennePromotion.getApprenants()
                        .removeIf(existing -> existing.getId().equals(id));
            }
            nouvellePromotion.getApprenants().add(apprenant);
            apprenant.setPromotion(nouvellePromotion);
        }

        return ApprenantMapper.toResponse(apprenantRepository.save(apprenant));
    }

    @Override
    public ApprenantResponse updateLevel(Long id, Niveau niveau) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        if (niveau == null) {
            throw new BadRequestException("Le niveau est obligatoire");
        }

        apprenant.setNiveau(niveau);
        return ApprenantMapper.toResponse(apprenantRepository.save(apprenant));
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> dashboard(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        Map<String, Object> dashboard = new LinkedHashMap<>();
        dashboard.put("apprenantId", apprenant.getId());
        dashboard.put("nomComplet", apprenant.getPrenom() + " " + apprenant.getNom());
        dashboard.put("niveau", apprenant.getNiveau());
        dashboard.put("promotionId", apprenant.getPromotion() == null
                ? null
                : apprenant.getPromotion().getId());
        dashboard.put("totalProjets", apprenant.getPromotion() == null
                ? 0
                : apprenant.getPromotion().getProjets().size());
        dashboard.put("totalLivrables", apprenant.getLivrables().size());
        return dashboard;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> statistics(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        Map<String, Object> statistics = new LinkedHashMap<>();
        statistics.put("apprenantId", apprenant.getId());
        statistics.put("niveau", apprenant.getNiveau());
        statistics.put("promotionId", apprenant.getPromotion() == null
                ? null
                : apprenant.getPromotion().getId());
        statistics.put("nombreProjets", apprenant.getPromotion() == null
                ? 0
                : apprenant.getPromotion().getProjets().size());
        statistics.put("nombreLivrables", apprenant.getLivrables().size());
        return statistics;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> progression(Long id) {
        Apprenant apprenant = apprenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Apprenant introuvable avec l'identifiant : " + id
                ));

        int totalLivrables = apprenant.getLivrables().size();
        int livrablesAnalyses = (int) apprenant.getLivrables().stream()
                .filter(livrable -> livrable.getStatut() == StatutLivrable.ANALYSE)
                .count();
        double tauxProgression = totalLivrables == 0
                ? 0D
                : Math.round((livrablesAnalyses * 100D / totalLivrables) * 100D) / 100D;

        Map<String, Object> progression = new LinkedHashMap<>();
        progression.put("apprenantId", apprenant.getId());
        progression.put("totalLivrables", totalLivrables);
        progression.put("livrablesSoumis", countByStatus(apprenant, StatutLivrable.SOUMIS));
        progression.put("livrablesEnAnalyse", countByStatus(apprenant, StatutLivrable.EN_ANALYSE));
        progression.put("livrablesAnalyses", livrablesAnalyses);
        progression.put("livrablesEnEchec", countByStatus(apprenant, StatutLivrable.ECHEC));
        progression.put("tauxProgression", tauxProgression);
        return progression;
    }

    private long countByStatus(Apprenant apprenant, StatutLivrable statut) {
        return apprenant.getLivrables().stream()
                .filter(livrable -> livrable.getStatut() == statut)
                .count();
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
