package youcode.ma.SkillCheckAI.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import youcode.ma.SkillCheckAI.dto.requests.CahierDesChargesRequest;
import youcode.ma.SkillCheckAI.dto.responses.CahierDesChargesResponse;
import youcode.ma.SkillCheckAI.services.CahierDesChargesService;

@RestController
@RequestMapping("/api/cahiers-des-charges")
@Tag(name = "Cahiers des charges", description = "Gestion des cahiers des charges")
@RequiredArgsConstructor
public class CahierDesChargesController {

    private final CahierDesChargesService cahierDesChargesService;

    @PostMapping
    @Operation(
            summary = "Créer un cahier des charges",
            description = "Crée un nouveau cahier des charges associé à un projet"
    )
    public ResponseEntity<CahierDesChargesResponse> create(
            @Valid @RequestBody CahierDesChargesRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cahierDesChargesService.create(request));
    }
}
