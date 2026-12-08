package youcode.ma.SkillCheckAI.services.impls;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import lombok.RequiredArgsConstructor;
import youcode.ma.SkillCheckAI.dto.requests.AdminRequest;
import youcode.ma.SkillCheckAI.dto.responses.AdminResponse;
import youcode.ma.SkillCheckAI.entities.Admin;
import youcode.ma.SkillCheckAI.mappers.AdminMapper;
import youcode.ma.SkillCheckAI.repositories.AdminRepository;
import youcode.ma.SkillCheckAI.repositories.AnalyseCodeRepository;
import youcode.ma.SkillCheckAI.repositories.ApprenantRepository;
import youcode.ma.SkillCheckAI.repositories.EvaluationRepository;
import youcode.ma.SkillCheckAI.repositories.FormateurRepository;
import youcode.ma.SkillCheckAI.repositories.ProjetRepository;
import youcode.ma.SkillCheckAI.repositories.UtilisateurRepository;
import youcode.ma.SkillCheckAI.exceptions.ConflictException;
import youcode.ma.SkillCheckAI.exceptions.ResourceNotFoundException;
import youcode.ma.SkillCheckAI.services.AdminService;

import java.util.LinkedHashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final AnalyseCodeRepository analyseCodeRepository;
    private final ApprenantRepository apprenantRepository;
    private final EvaluationRepository evaluationRepository;
    private final FormateurRepository formateurRepository;
    private final ProjetRepository projetRepository;
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AdminResponse create(AdminRequest request) {
        if (utilisateurRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
        }

        Admin admin = AdminMapper.toEntity(request);
        admin.setPassword(passwordEncoder.encode(request.getPassword()));
        Admin savedAdmin = adminRepository.save(admin);
        return AdminMapper.toResponse(savedAdmin);
    }

    @Override
    public Page<AdminResponse> findAll(String search, Pageable pageable) {
        if (search == null || search.isBlank()) {
            return adminRepository.findAll(pageable).map(AdminMapper::toResponse);
        }

        String keyword = search.trim();
        return adminRepository
                .findByNomContainingIgnoreCaseOrPrenomContainingIgnoreCaseOrEmailContainingIgnoreCase(
                        keyword, keyword, keyword, pageable
                )
                .map(AdminMapper::toResponse);
    }

    @Override
    public AdminResponse findById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Administrateur introuvable avec l'identifiant : " + id
                ));

        return AdminMapper.toResponse(admin);
    }

    @Override
    public AdminResponse update(Long id, AdminRequest request) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Administrateur introuvable avec l'identifiant : " + id
                ));

        utilisateurRepository.findByEmail(request.getEmail())
                .filter(utilisateur -> !utilisateur.getId().equals(id))
                .ifPresent(utilisateur -> {
                    throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                });

        admin.setNom(request.getNom());
        admin.setPrenom(request.getPrenom());
        admin.setEmail(request.getEmail());
        admin.setPassword(passwordEncoder.encode(request.getPassword()));

        return AdminMapper.toResponse(adminRepository.save(admin));
    }

    @Override
    public AdminResponse partialUpdate(Long id, AdminRequest request) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Administrateur introuvable avec l'identifiant : " + id
                ));

        if (hasText(request.getEmail()) && !request.getEmail().equalsIgnoreCase(admin.getEmail())) {
            utilisateurRepository.findByEmail(request.getEmail())
                    .ifPresent(utilisateur -> {
                        throw new ConflictException("Un utilisateur existe déjà avec cette adresse e-mail");
                    });
            admin.setEmail(request.getEmail());
        }

        if (hasText(request.getNom())) {
            admin.setNom(request.getNom());
        }
        if (hasText(request.getPrenom())) {
            admin.setPrenom(request.getPrenom());
        }
        if (hasText(request.getPassword())) {
            admin.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        return AdminMapper.toResponse(adminRepository.save(admin));
    }

    @Override
    public void delete(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Administrateur introuvable avec l'identifiant : " + id
                ));

        adminRepository.delete(admin);
    }

    @Override
    public Map<String, Object> dashboard() {
        Map<String, Object> dashboard = new LinkedHashMap<>();
        dashboard.put("totalUtilisateurs", utilisateurRepository.count());
        dashboard.put("totalAdministrateurs", adminRepository.count());
        dashboard.put("totalApprenants", apprenantRepository.count());
        dashboard.put("totalFormateurs", formateurRepository.count());
        dashboard.put("totalProjets", projetRepository.count());
        dashboard.put("totalEvaluations", evaluationRepository.count());
        dashboard.put("totalAnalyses", analyseCodeRepository.count());
        return dashboard;
    }

    private boolean hasText(String value) {
        return value != null && !value.isBlank();
    }
}
