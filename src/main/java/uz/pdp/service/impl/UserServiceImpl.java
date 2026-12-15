package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.User;
import uz.pdp.edutrack.repository.UserRepository;
import uz.pdp.edutrack.service.UserService;

@Service
public class UserServiceImpl
        extends AbstractCrudService<User>
        implements UserService {

    public UserServiceImpl(UserRepository repository) {
        super(repository);
    }
}
