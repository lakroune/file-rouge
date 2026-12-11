package youcode.ma.Nexskill.services.impls;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import youcode.ma.Nexskill.dto.requests.AdminRequest;
import youcode.ma.Nexskill.dto.responses.AdminResponse;
import youcode.ma.Nexskill.entities.Admin;
import youcode.ma.Nexskill.mappers.AdminMapper;
import youcode.ma.Nexskill.repositories.AdminRepository;
import youcode.ma.Nexskill.services.AdminService;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;

    @Override
    public AdminResponse create(AdminRequest request) {
        Admin admin = AdminMapper.toEntity(request);
        Admin savedAdmin = adminRepository.save(admin);
        return AdminMapper.toResponse(savedAdmin);
    }
}
