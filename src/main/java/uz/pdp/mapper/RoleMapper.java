package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Role;

@Component
public class RoleMapper {

    public Role toEntity(Role entity) {
        return entity;
    }

    public Role toModel(Role entity) {
        return entity;
    }
}
