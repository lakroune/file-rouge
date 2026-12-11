package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.requests.CahierDesChargesRequest;
import youcode.ma.Nexskill.dto.responses.CahierDesChargesResponse;
import youcode.ma.Nexskill.entities.CahierDesCharges;
import youcode.ma.Nexskill.entities.Projet;

public final class CahierDesChargesMapper {

    private CahierDesChargesMapper() {
    }

    public static CahierDesCharges toEntity(CahierDesChargesRequest request, Projet projet) {
        if (request == null) {
            return null;
        }
        CahierDesCharges cahierDesCharges = new CahierDesCharges(request.getTitre(), request.getContenu());
        cahierDesCharges.setProjet(projet);
        return cahierDesCharges;
    }

    public static CahierDesChargesResponse toResponse(CahierDesCharges cahierDesCharges) {
        if (cahierDesCharges == null) {
            return null;
        }
        return new CahierDesChargesResponse(
                cahierDesCharges.getId(),
                cahierDesCharges.getTitre(),
                cahierDesCharges.getContenu(),
                cahierDesCharges.getDateCreation(),
                cahierDesCharges.getProjet() == null ? null : cahierDesCharges.getProjet().getId()
        );
    }
}
