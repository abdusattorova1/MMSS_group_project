package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Role;
import uz.pdp.repository.RoleRepository;
import uz.pdp.service.RoleService;

@Service
public class RoleServiceImpl
        extends AbstractCrudService<Role>
        implements RoleService {

    public RoleServiceImpl(RoleRepository repository) {
        super(repository);
    }
}