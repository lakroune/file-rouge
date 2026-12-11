package youcode.ma.Nexskill.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Map;
import youcode.ma.Nexskill.dto.requests.ApprenantRequest;
import youcode.ma.Nexskill.dto.responses.ApprenantResponse;
import youcode.ma.Nexskill.dto.responses.PromotionResponse;
import youcode.ma.Nexskill.enums.Niveau;

public interface ApprenantService {

    ApprenantResponse create(ApprenantRequest request);

    Page<ApprenantResponse> findAll(String search, Niveau niveau, Long promotionId, Pageable pageable);

    ApprenantResponse findById(Long id);

    ApprenantResponse update(Long id, ApprenantRequest request);

    ApprenantResponse partialUpdate(Long id, ApprenantRequest request);

    ApprenantResponse delete(Long id);

    PromotionResponse findPromotion(Long id);

    ApprenantResponse transferPromotion(Long id, Long promotionId);

    ApprenantResponse updateLevel(Long id, Niveau niveau);

    Map<String, Object> dashboard(Long id);

    Map<String, Object> statistics(Long id);

    Map<String, Object> progression(Long id);
}
