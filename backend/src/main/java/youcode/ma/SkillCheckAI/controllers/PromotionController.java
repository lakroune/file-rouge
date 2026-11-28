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
import youcode.ma.SkillCheckAI.dto.requests.PromotionRequest;
import youcode.ma.SkillCheckAI.dto.responses.ApprenantResponse;
import youcode.ma.SkillCheckAI.dto.responses.EvaluationResponse;
import youcode.ma.SkillCheckAI.dto.responses.FormateurResponse;
import youcode.ma.SkillCheckAI.dto.responses.PromotionResponse;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Promotions", description = "Gestion des promotions")
public class PromotionController {

    @PostMapping("/promotions")
    @Operation(summary = "Créer une promotion")
    public void create(@Valid @RequestBody PromotionRequest request) {
    }

    @GetMapping("/promotions")
    @Operation(summary = "Lister les promotions avec pagination")
    public Page<PromotionResponse> findAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Boolean active,
            Pageable pageable
    ) {
        return null;
    }

    @GetMapping("/promotions/{id}")
    @Operation(summary = "Consulter une promotion")
    public PromotionResponse findById(@PathVariable Long id) {
        return null;
    }

    @PutMapping("/promotions/{id}")
    @Operation(summary = "Modifier une promotion")
    public void update(
            @PathVariable Long id,
            @Valid @RequestBody PromotionRequest request
    ) {
    }

    @PatchMapping("/promotions/{id}")
    @Operation(summary = "Modifier partiellement une promotion")
    public void partialUpdate(
            @PathVariable Long id,
            @RequestBody PromotionRequest request
    ) {
    }

    @DeleteMapping("/promotions/{id}")
    @Operation(summary = "Supprimer une promotion")
    public void delete(@PathVariable Long id) {
    }

    @GetMapping("/promotions/{id}/apprenants")
    @Operation(summary = "Lister les apprenants d'une promotion")
    public List<ApprenantResponse> findApprenants(@PathVariable Long id) {
        return null;
    }

    @PostMapping("/promotions/{id}/apprenants/{apprenantId}")
    @Operation(summary = "Affecter un apprenant à une promotion")
    public void addApprenant(
            @PathVariable Long id,
            @PathVariable Long apprenantId
    ) {
    }

    @DeleteMapping("/promotions/{id}/apprenants/{apprenantId}")
    @Operation(summary = "Retirer un apprenant")
    public void removeApprenant(
            @PathVariable Long id,
            @PathVariable Long apprenantId
    ) {
    }

    @GetMapping("/promotions/{id}/formateurs")
    @Operation(summary = "Lister les formateurs de la promotion")
    public List<FormateurResponse> findFormateurs(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/promotions/{id}/evaluations")
    @Operation(summary = "Lister les évaluations de la promotion")
    public List<EvaluationResponse> findEvaluations(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/promotions/{id}/statistiques")
    @Operation(summary = "Consulter les statistiques de la promotion")
    public Map<String, Object> statistics(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/promotions/{id}/dashboard")
    @Operation(summary = "Consulter le tableau de bord de la promotion")
    public Map<String, Object> dashboard(@PathVariable Long id) {
        return null;
    }
}
