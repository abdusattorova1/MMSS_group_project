package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Group;
import uz.pdp.repository.GroupRepository;
import uz.pdp.service.GroupService;

@Service
public class GroupServiceImpl
        extends AbstractCrudService<Group>
        implements GroupService {

    public GroupServiceImpl(GroupRepository repository) {
        super(repository);
    }
}