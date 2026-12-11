package youcode.ma.Nexskill.controllers;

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
import youcode.ma.Nexskill.dto.requests.ApprenantRequest;
import youcode.ma.Nexskill.dto.responses.ApprenantResponse;
import youcode.ma.Nexskill.dto.responses.PromotionResponse;
import youcode.ma.Nexskill.enums.Niveau;
import youcode.ma.Nexskill.services.ApprenantService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Apprenants", description = "Gestion des apprenants")
@RequiredArgsConstructor
public class ApprenantController {

    private final ApprenantService apprenantService;

    @PostMapping("/apprenants")
    @Operation(summary = "Créer un apprenant")
    public ApprenantResponse create(@Valid @RequestBody ApprenantRequest request) {
        return apprenantService.create(request);
    } 

    @GetMapping("/apprenants")
    @Operation(summary = "Lister les apprenants avec pagination")
    public Page<ApprenantResponse> findAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Niveau niveau,
            @RequestParam(required = false) Long promotionId,
            Pageable pageable
    ) {
        return apprenantService.findAll(search, niveau, promotionId, pageable);
    }

    @GetMapping("/apprenants/{id}")
    @Operation(summary = "Consulter un apprenant")
    public ApprenantResponse findById(@PathVariable Long id) {
        return apprenantService.findById(id);
    }

    @PutMapping("/apprenants/{id}")
    @Operation(summary = "Modifier un apprenant")
    public ApprenantResponse update(
            @PathVariable Long id,
            @Valid @RequestBody ApprenantRequest request
    ) {
        return apprenantService.update(id, request);
    }

    @PatchMapping("/apprenants/{id}")
    @Operation(summary = "Modifier partiellement un apprenant")
    public ApprenantResponse partialUpdate(
            @PathVariable Long id,
            @RequestBody ApprenantRequest request
    ) {
        return apprenantService.partialUpdate(id, request);
    }

    @DeleteMapping("/apprenants/{id}")
    @Operation(summary = "Supprimer un apprenant")
    public ApprenantResponse delete(@PathVariable Long id) {
        return apprenantService.delete(id);
    }

    @GetMapping("/apprenants/{id}/promotion")
    @Operation(summary = "Consulter la promotion de l'apprenant")
    public PromotionResponse findPromotion(@PathVariable Long id) {
        return apprenantService.findPromotion(id);
    }

    @PatchMapping("/apprenants/{id}/promotion/{promotionId}")
    @Operation(summary = "Transférer vers une autre promotion")
    public ApprenantResponse transferPromotion(
            @PathVariable Long id,
            @PathVariable Long promotionId
    ) {
        return apprenantService.transferPromotion(id, promotionId);
    }

    @PatchMapping("/apprenants/{id}/niveau")
    @Operation(summary = "Modifier le niveau de l'apprenant")
    public ApprenantResponse updateLevel(
            @PathVariable Long id,
            @RequestParam Niveau niveau
    ) {
        return apprenantService.updateLevel(id, niveau);
    }

    @GetMapping("/apprenants/{id}/dashboard")
    @Operation(summary = "Consulter le tableau de bord")
    public Map<String, Object> dashboard(@PathVariable Long id) {
        return apprenantService.dashboard(id);
    }

    @GetMapping("/apprenants/{id}/statistiques")
    @Operation(summary = "Consulter les statistiques personnelles")
    public Map<String, Object> statistics(@PathVariable Long id) {
        return apprenantService.statistics(id);
    }

    @GetMapping("/apprenants/{id}/progression")
    @Operation(summary = "Consulter la progression globale")
    public Map<String, Object> progression(@PathVariable Long id) {
        return apprenantService.progression(id);
    }

    @GetMapping("/apprenants/{id}/historique")
    @Operation(summary = "Consulter l'historique des activités")
    public Map<String, Object> history(@PathVariable Long id) {
        return null;
    }

}
