package youcode.ma.Nexskill.dto.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import youcode.ma.Nexskill.enums.StatutExigence;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResultatExigenceRequest {

    @NotNull
    private StatutExigence statut;

    private String justification;

    private String preuve;

    @NotNull
    private Long analyseCodeId;

    @NotNull
    private Long exigenceId;
}
