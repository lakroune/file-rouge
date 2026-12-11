package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.requests.SolutionRequest;
import youcode.ma.Nexskill.dto.responses.SolutionResponse;
import youcode.ma.Nexskill.entities.Solution;
import youcode.ma.Nexskill.entities.MiseEnSituation;

public final class SolutionMapper {

    private SolutionMapper() {
    }

    public static Solution toEntity(SolutionRequest request, MiseEnSituation miseEnSituation) {
        if (request == null) {
            return null;
        }
        Solution solution = new Solution(request.getContenu(), request.getNote(), request.getFeedback());
        solution.setMiseEnSituation(miseEnSituation);
        return solution;
    }

    public static SolutionResponse toResponse(Solution solution) {
        if (solution == null) {
            return null;
        }
        return new SolutionResponse(
                solution.getId(),
                solution.getContenu(),
                solution.getDateSoumission(),
                solution.getNote(),
                solution.getFeedback(),
                solution.getMiseEnSituation() == null ? null : solution.getMiseEnSituation().getId()
        );
    }
}
