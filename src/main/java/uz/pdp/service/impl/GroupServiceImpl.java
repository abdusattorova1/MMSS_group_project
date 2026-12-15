package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Group;
import uz.pdp.edutrack.repository.GroupRepository;
import uz.pdp.edutrack.service.GroupService;

@Service
public class GroupServiceImpl
        extends AbstractCrudService<Group>
        implements GroupService {

    public GroupServiceImpl(GroupRepository repository) {
        super(repository);
    }
}