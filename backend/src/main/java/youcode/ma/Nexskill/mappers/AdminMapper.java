package youcode.ma.Nexskill.mappers;

import youcode.ma.Nexskill.dto.requests.AdminRequest;
import youcode.ma.Nexskill.dto.responses.AdminResponse;
import youcode.ma.Nexskill.entities.Admin;

public final class AdminMapper {

    private AdminMapper() {
    }

    public static Admin toEntity(AdminRequest request) {
        if (request == null) {
            return null;
        }
        return new Admin(
                request.getNom(),
                request.getPrenom(),
                request.getEmail(),
                request.getPassword()
        );
    }

    public static AdminResponse toResponse(Admin admin) {
        if (admin == null) {
            return null;
        }
        return new AdminResponse(
                admin.getId(),
                admin.getNom(),
                admin.getPrenom(),
                admin.getEmail(),
                admin.getDateCreation()
        );
    }
}
