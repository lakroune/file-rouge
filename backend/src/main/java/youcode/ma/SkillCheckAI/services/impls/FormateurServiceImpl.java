package youcode.ma.SkillCheckAI.services.impls;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import youcode.ma.SkillCheckAI.dto.requests.FormateurRequest;
import youcode.ma.SkillCheckAI.dto.responses.ApprenantResponse;
import youcode.ma.SkillCheckAI.dto.responses.FormateurResponse;
import youcode.ma.SkillCheckAI.dto.responses.PromotionResponse;
import youcode.ma.SkillCheckAI.entities.Formateur;
import youcode.ma.SkillCheckAI.entities.Promotion;
import youcode.ma.SkillCheckAI.exceptions.ConflictException;
import youcode.ma.SkillCheckAI.exceptions.ResourceNotFoundException;
import youcode.ma.SkillCheckAI.mappers.FormateurMapper;
import youcode.ma.SkillCheckAI.mappers.ApprenantMapper;
import youcode.ma.SkillCheckAI.mappers.PromotionMapper;
import youcode.ma.SkillCheckAI.repositories.FormateurRepository;
import youcode.ma.SkillCheckAI.repositories.PromotionRepository;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.services.FormateurService;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FormateurServiceImpl implements FormateurService {

    private final FormateurRepository formateurRepository;
    private final PromotionRepository promotionRepository;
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

    @Override
    public Page<FormateurResponse> findAll(String search, String specialite, Pageable pageable) {
        String searchKeyword = search == null ? "" : search.trim();
        String specialiteKeyword = specialite == null ? "" : specialite.trim();

        Specification<Formateur> specification = (root, query, builder) -> builder.conjunction();

        if (!searchKeyword.isBlank()) {
            String pattern = "%" + searchKeyword.toLowerCase() + "%";
            specification = specification.and((root, query, builder) -> builder.or(
                    builder.like(builder.lower(root.get("nom")), pattern),
                    builder.like(builder.lower(root.get("prenom")), pattern),
                    builder.like(builder.lower(root.get("email")), pattern)
            ));
        }

        if (!specialiteKeyword.isBlank()) {
            String pattern = "%" + specialiteKeyword.toLowerCase() + "%";
            specification = specification.and((root, query, builder) ->
                    builder.like(builder.lower(root.get("specialite")), pattern));
        }

        return formateurRepository.findAll(specification, pageable).map(FormateurMapper::toResponse);
    }

    @Override
    public FormateurResponse findById(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        return FormateurMapper.toResponse(formateur);
    }

    @Override
    public FormateurResponse update(Long id, FormateurRequest request) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        utilisateurRepository.findByEmail(request.getEmail())
                .filter(utilisateur -> !utilisateur.getId().equals(id))
                .ifPresent(utilisateur -> {
                    throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                });

        formateur.setNom(request.getNom());
        formateur.setPrenom(request.getPrenom());
        formateur.setEmail(request.getEmail());
        formateur.setPassword(passwordEncoder.encode(request.getPassword()));
        formateur.setSpecialite(request.getSpecialite());

        return FormateurMapper.toResponse(formateurRepository.save(formateur));
    }

    @Override
    public FormateurResponse partialUpdate(Long id, FormateurRequest request) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        if (hasText(request.getEmail()) && !request.getEmail().equalsIgnoreCase(formateur.getEmail())) {
            utilisateurRepository.findByEmail(request.getEmail())
                    .ifPresent(utilisateur -> {
                        throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                    });
            formateur.setEmail(request.getEmail());
        }

        if (hasText(request.getNom())) {
            formateur.setNom(request.getNom());
        }
        if (hasText(request.getPrenom())) {
            formateur.setPrenom(request.getPrenom());
        }
        if (hasText(request.getPassword())) {
            formateur.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (hasText(request.getSpecialite())) {
            formateur.setSpecialite(request.getSpecialite());
        }

        return FormateurMapper.toResponse(formateurRepository.save(formateur));
    }

    @Override
    public FormateurResponse delete(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        FormateurResponse response = FormateurMapper.toResponse(formateur);
        formateurRepository.delete(formateur);
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PromotionResponse> findPromotions(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        return formateur.getPromotions().stream()
                .map(PromotionMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public FormateurResponse addPromotion(Long id, Long promotionId) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Promotion introuvable avec l'identifiant : " + promotionId
                ));

        boolean alreadyAssigned = formateur.getPromotions().stream()
                .anyMatch(existingPromotion -> existingPromotion.getId().equals(promotionId));
        if (!alreadyAssigned) {
            formateur.getPromotions().add(promotion);
            promotion.getFormateurs().add(formateur);
        }

        return FormateurMapper.toResponse(formateurRepository.save(formateur));
    }

    @Override
    @Transactional
    public FormateurResponse removePromotion(Long id, Long promotionId) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));
        Promotion promotion = promotionRepository.findById(promotionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Promotion introuvable avec l'identifiant : " + promotionId
                ));

        formateur.getPromotions().removeIf(existingPromotion -> existingPromotion.getId().equals(promotionId));
        promotion.getFormateurs().removeIf(existingFormateur -> existingFormateur.getId().equals(id));

        return FormateurMapper.toResponse(formateurRepository.save(formateur));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ApprenantResponse> findApprenants(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        return formateur.getPromotions().stream()
                .flatMap(promotion -> promotion.getApprenants().stream())
                .collect(Collectors.toMap(
                        apprenant -> apprenant.getId(),
                        Function.identity(),
                        (first, second) -> first,
                        LinkedHashMap::new
                ))
                .values()
                .stream()
                .map(ApprenantMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> dashboard(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        long totalApprenants = formateur.getPromotions().stream()
                .flatMap(promotion -> promotion.getApprenants().stream())
                .map(apprenant -> apprenant.getId())
                .distinct()
                .count();

        Map<String, Object> dashboard = new LinkedHashMap<>();
        dashboard.put("formateurId", formateur.getId());
        dashboard.put("nomComplet", formateur.getPrenom() + " " + formateur.getNom());
        dashboard.put("totalProjets", formateur.getProjets().size());
        dashboard.put("totalPromotions", formateur.getPromotions().size());
        dashboard.put("totalApprenants", totalApprenants);
        dashboard.put("totalEvaluations", formateur.getEvaluations().size());
        return dashboard;
    }

    @Override
    @Transactional(readOnly = true)
    public Map<String, Object> statistics(Long id) {
        Formateur formateur = formateurRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Formateur introuvable avec l'identifiant : " + id
                ));

        long totalApprenants = formateur.getPromotions().stream()
                .flatMap(promotion -> promotion.getApprenants().stream())
                .map(apprenant -> apprenant.getId())
                .distinct()
                .count();

        Map<String, Object> statistics = new LinkedHashMap<>();
        statistics.put("formateurId", formateur.getId());
        statistics.put("specialite", formateur.getSpecialite());
        statistics.put("nombreProjets", formateur.getProjets().size());
        statistics.put("nombrePromotions", formateur.getPromotions().size());
        statistics.put("nombreApprenants", totalApprenants);
        statistics.put("nombreEvaluations", formateur.getEvaluations().size());
        return statistics;
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
