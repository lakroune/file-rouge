package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.requests.LivrableRequest;
import youcode.ma.Nexskill.dto.responses.LivrableResponse;
import youcode.ma.Nexskill.entities.Apprenant;
import youcode.ma.Nexskill.entities.Livrable;
import youcode.ma.Nexskill.entities.Projet;

public final class LivrableMapper {

    private LivrableMapper() {
    }

    public static Livrable toEntity(
            LivrableRequest request,
            Apprenant apprenant,
            Projet projet
    ) {
        if (request == null) {
            return null;
        }
        Livrable livrable = new Livrable(
                request.getUrlGithub(),
                request.getCommitHash(),
                null,
                request.getStatut(),
                apprenant
        );
        livrable.setProjet(projet);
        return livrable;
    }

    public static LivrableResponse toResponse(Livrable livrable) {
        if (livrable == null) {
            return null;
        }
        return new LivrableResponse(
                livrable.getId(),
                livrable.getUrlGithub(),
                livrable.getCommitHash(),
                livrable.getDateSoumission(),
                livrable.getStatut(),
                livrable.getApprenant() == null ? null : livrable.getApprenant().getId(),
                livrable.getProjet() == null ? null : livrable.getProjet().getId(),
                livrable.getAnalysesCode().stream().map(analyse -> analyse.getId()).toList()
        );
    }
}
