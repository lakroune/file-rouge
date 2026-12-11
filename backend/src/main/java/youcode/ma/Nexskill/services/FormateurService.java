package youcode.ma.Nexskill.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import youcode.ma.Nexskill.dto.requests.FormateurRequest;
import youcode.ma.Nexskill.dto.responses.ApprenantResponse;
import youcode.ma.Nexskill.dto.responses.FormateurResponse;
import youcode.ma.Nexskill.dto.responses.PromotionResponse;

import java.util.List;
import java.util.Map;

public interface FormateurService {

    FormateurResponse create(FormateurRequest request);

    Page<FormateurResponse> findAll(String search, String specialite, Pageable pageable);

    FormateurResponse findById(Long id);

    FormateurResponse update(Long id, FormateurRequest request);

    FormateurResponse partialUpdate(Long id, FormateurRequest request);

    FormateurResponse delete(Long id);

    List<PromotionResponse> findPromotions(Long id);

    FormateurResponse addPromotion(Long id, Long promotionId);

    FormateurResponse removePromotion(Long id, Long promotionId);

    List<ApprenantResponse> findApprenants(Long id);

    Map<String, Object> dashboard(Long id);

    Map<String, Object> statistics(Long id);
}
