package youcode.ma.Nexskill.services;

import youcode.ma.Nexskill.dto.requests.CahierDesChargesRequest;
import youcode.ma.Nexskill.dto.responses.CahierDesChargesResponse;

public interface CahierDesChargesService {

    CahierDesChargesResponse create(CahierDesChargesRequest request);
}
