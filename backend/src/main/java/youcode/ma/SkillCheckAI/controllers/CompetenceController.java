package youcode.ma.SkillCheckAI.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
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
import youcode.ma.SkillCheckAI.dto.requests.CompetenceRequest;
import youcode.ma.SkillCheckAI.dto.responses.CompetenceResponse;
import youcode.ma.SkillCheckAI.dto.responses.MiseEnSituationResponse;
import youcode.ma.SkillCheckAI.dto.responses.ProjetResponse;
import youcode.ma.SkillCheckAI.dto.responses.QuestionResponse;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Compétences", description = "Gestion des compétences")
public class CompetenceController {

    @PostMapping("/competences")
    @Operation(summary = "Créer une compétence")
    public void create(@Valid @RequestBody CompetenceRequest request) {
    }

    @GetMapping("/competences")
    @Operation(summary = "Lister les compétences avec pagination")
    public Page<CompetenceResponse> findAll(
            @RequestParam(required = false) String search,
            Pageable pageable
    ) {
        return null;
    }

    @GetMapping("/competences/{id}")
    @Operation(summary = "Consulter une compétence")
    public CompetenceResponse findById(@PathVariable Long id) {
        return null;
    }

    @PutMapping("/competences/{id}")
    @Operation(summary = "Modifier une compétence")
    public void update(
            @PathVariable Long id,
            @Valid @RequestBody CompetenceRequest request
    ) {
    }

    @PatchMapping("/competences/{id}")
    @Operation(summary = "Modifier partiellement une compétence")
    public void partialUpdate(
            @PathVariable Long id,
            @RequestBody CompetenceRequest request
    ) {
    }

    @DeleteMapping("/competences/{id}")
    @Operation(summary = "Supprimer une compétence")
    public void delete(@PathVariable Long id) {
    }

    @GetMapping("/competences/{id}/projets")
    @Operation(summary = "Lister les projets associés")
    public List<ProjetResponse> findProjets(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/competences/{id}/questions")
    @Operation(summary = "Lister les questions associées")
    public List<QuestionResponse> findQuestions(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/competences/{id}/mises-en-situation")
    @Operation(summary = "Lister les mises en situation associées")
    public List<MiseEnSituationResponse> findMisesEnSituation(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/competences/{id}/statistiques")
    @Operation(summary = "Consulter les statistiques d'une compétence")
    public Map<String, Object> statistics(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/apprenants/{apprenantId}/competences")
    @Operation(summary = "Consulter les compétences évaluées d'un apprenant")
    public List<CompetenceResponse> findByApprenantId(@PathVariable Long apprenantId) {
        return null;
    }

    @GetMapping("/apprenants/{apprenantId}/competences/{competenceId}/progression")
    @Operation(summary = "Consulter la progression dans une compétence")
    public Map<String, Object> progression(
            @PathVariable Long apprenantId,
            @PathVariable Long competenceId
    ) {
        return null;
    }

    @GetMapping("/promotions/{promotionId}/competences/statistiques")
    @Operation(summary = "Consulter les statistiques des compétences d'une promotion")
    public Map<String, Object> statisticsByPromotion(@PathVariable Long promotionId) {
        return null;
    }
}
