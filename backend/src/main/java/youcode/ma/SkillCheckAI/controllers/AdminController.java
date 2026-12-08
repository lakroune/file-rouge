package youcode.ma.SkillCheckAI.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import youcode.ma.SkillCheckAI.dto.requests.AdminRequest;
import youcode.ma.SkillCheckAI.dto.responses.AdminResponse;
import youcode.ma.SkillCheckAI.services.AdminService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Administrateurs", description = "Gestion des administrateurs")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/admins")
    @Operation(summary = "Créer un administrateur")
    public AdminResponse create(@Valid @RequestBody AdminRequest request) {
        return adminService.create(request);
    }

    @GetMapping("/admins")
    @Operation(summary = "Lister les administrateurs avec pagination")
    public Page<AdminResponse> findAll(
            @RequestParam(required = false) String search,
            Pageable pageable
    ) {
        return adminService.findAll(search, pageable);
    }

    @GetMapping("/admins/{id}")
    @Operation(summary = "Consulter un administrateur")
    public AdminResponse findById(@PathVariable Long id) {
        return adminService.findById(id);
    }

    @PutMapping("/admins/{id}")
    @Operation(summary = "Modifier un administrateur")
    public AdminResponse update(
            @PathVariable Long id,
            @Valid @RequestBody AdminRequest request
    ) {
        return adminService.update(id, request);
    }

    @PatchMapping("/admins/{id}")
    @Operation(summary = "Modifier partiellement un administrateur")
    public AdminResponse partialUpdate(
            @PathVariable Long id,
            @RequestBody AdminRequest request
    ) {
        return adminService.partialUpdate(id, request);
    }

    @DeleteMapping("/admins/{id}")
    @Operation(summary = "Supprimer un administrateur")
    public void delete(@PathVariable Long id) {
        adminService.delete(id);
    }

    @GetMapping("/admins/dashboard")
    @Operation(summary = "Consulter le tableau de bord global")
    public Map<String, Object> dashboard() {
        return adminService.dashboard();
    }

    @GetMapping("/admins/statistiques")
    @Operation(summary = "Consulter les statistiques de la plateforme")
    public Map<String, Object> statistics() {
        return null;
    }

    @GetMapping("/admins/statistiques/utilisateurs")
    @Operation(summary = "Consulter les statistiques des utilisateurs")
    public Map<String, Object> userStatistics() {
        return null;
    }

    @GetMapping("/admins/statistiques/projets")
    @Operation(summary = "Consulter les statistiques des projets")
    public Map<String, Object> projectStatistics() {
        return null;
    }

    @GetMapping("/admins/statistiques/evaluations")
    @Operation(summary = "Consulter les statistiques des évaluations")
    public Map<String, Object> evaluationStatistics() {
        return null;
    }

    @GetMapping("/admins/statistiques/analyses")
    @Operation(summary = "Consulter les statistiques des analyses IA")
    public Map<String, Object> analysisStatistics() {
        return null;
    }

}
