package youcode.ma.Nexskill.controllers;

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
import youcode.ma.Nexskill.dto.requests.AdminRequest;
import youcode.ma.Nexskill.dto.responses.AdminResponse;
import youcode.ma.Nexskill.services.AdminService;

@RestController
@RequestMapping("/api/admins")
@Tag(name = "Administrateurs", description = "Gestion des administrateurs")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping
    @Operation(
            summary = "Créer un administrateur",
            description = "Crée un nouvel administrateur"
    )
    public ResponseEntity<AdminResponse> create(@Valid @RequestBody AdminRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(adminService.create(request));
    }
}
