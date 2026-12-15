package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Role;
import uz.pdp.edutrack.repository.RoleRepository;
import uz.pdp.edutrack.service.RoleService;

@Service
public class RoleServiceImpl
        extends AbstractCrudService<Role>
        implements RoleService {

    public RoleServiceImpl(RoleRepository repository) {
        super(repository);
    }
}