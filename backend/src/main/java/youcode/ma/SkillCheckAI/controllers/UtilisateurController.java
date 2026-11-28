package youcode.ma.SkillCheckAI.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import youcode.ma.SkillCheckAI.dto.responses.UtilisateurResponse;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Utilisateurs", description = "Gestion des utilisateurs")
public class UtilisateurController {

    @GetMapping("/utilisateurs")
    @Operation(summary = "Lister les utilisateurs avec pagination")
    public Page<UtilisateurResponse> findAll(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Boolean actif,
            Pageable pageable
    ) {
        return null;
    }

    @GetMapping("/utilisateurs/{id}")
    @Operation(summary = "Consulter un utilisateur")
    public UtilisateurResponse findById(@PathVariable Long id) {
        return null;
    }

    @GetMapping("/utilisateurs/me")
    @Operation(summary = "Consulter le profil de l'utilisateur connecté")
    public UtilisateurResponse currentUser() {
        return null;
    }

    @PutMapping("/utilisateurs/me")
    @Operation(summary = "Modifier son profil")
    public void updateProfile(@RequestBody Map<String, String> profile) {
    }

    @PatchMapping("/utilisateurs/me/password")
    @Operation(summary = "Modifier son mot de passe")
    public void updatePassword(@RequestBody Map<String, String> passwords) {
    }

    @PatchMapping("/utilisateurs/{id}/activer")
    @Operation(summary = "Activer un compte")
    public void activate(@PathVariable Long id) {
    }

    @PatchMapping("/utilisateurs/{id}/desactiver")
    @Operation(summary = "Désactiver un compte")
    public void deactivate(@PathVariable Long id) {
    }

    @GetMapping("/utilisateurs/statistiques")
    @Operation(summary = "Consulter les statistiques des utilisateurs")
    public Map<String, Object> statistics() {
        return null;
    }
}
