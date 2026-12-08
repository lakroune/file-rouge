package youcode.ma.SkillCheckAI.services;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import youcode.ma.SkillCheckAI.dto.requests.AdminRequest;
import youcode.ma.SkillCheckAI.dto.responses.AdminResponse;

import java.util.Map;

public interface AdminService {

    AdminResponse create(AdminRequest request);

    Page<AdminResponse> findAll(String search, Pageable pageable);

    AdminResponse findById(Long id);

    AdminResponse update(Long id, AdminRequest request);

    AdminResponse partialUpdate(Long id, AdminRequest request);

    void delete(Long id);

    Map<String, Object> dashboard();
}
