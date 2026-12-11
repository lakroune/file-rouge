package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.responses.UtilisateurResponse;
import youcode.ma.Nexskill.entities.Utilisateur;

public final class UtilisateurMapper {

    private UtilisateurMapper() {
    }

    public static UtilisateurResponse toResponse(Utilisateur utilisateur) {
        if (utilisateur == null) {
            return null;
        }
        return new UtilisateurResponse(
                utilisateur.getId(),
                utilisateur.getNom(),
                utilisateur.getPrenom(),
                utilisateur.getEmail(),
                utilisateur.getDateCreation()
        );
    }
}
