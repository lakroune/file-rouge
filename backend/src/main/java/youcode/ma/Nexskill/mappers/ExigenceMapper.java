package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.requests.ExigenceRequest;
import youcode.ma.Nexskill.dto.responses.ExigenceResponse;
import youcode.ma.Nexskill.entities.Exigence;
import youcode.ma.Nexskill.entities.CahierDesCharges;

public final class ExigenceMapper {

    private ExigenceMapper() {
    }

    public static Exigence toEntity(ExigenceRequest request, CahierDesCharges cahierDesCharges) {
        if (request == null) {
            return null;
        }
        Exigence exigence = new Exigence(
                request.getTitre(),
                request.getDescription(),
                request.isObligatoire()
        );
        exigence.setCahierDesCharges(cahierDesCharges);
        return exigence;
    }

    public static ExigenceResponse toResponse(Exigence exigence) {
        if (exigence == null) {
            return null;
        }
        return new ExigenceResponse(
                exigence.getId(),
                exigence.getTitre(),
                exigence.getDescription(),
                exigence.isObligatoire(),
                exigence.getCahierDesCharges() == null ? null : exigence.getCahierDesCharges().getId()
        );
    }
}
