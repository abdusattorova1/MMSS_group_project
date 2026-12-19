package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.RoleResponse;
import uz.pdp.entity.Role;

@Component
public class RoleMapper {

    public RoleResponse toResponse(Role role) {
        return RoleResponse.builder()
                .id(role.getId())
                .name(role.getName().name())
                .build();
    }
}
