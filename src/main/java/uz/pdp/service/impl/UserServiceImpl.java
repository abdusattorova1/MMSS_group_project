package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.User;
import uz.pdp.repository.UserRepository;
import uz.pdp.service.UserService;

@Service
public class UserServiceImpl
        extends AbstractCrudService<User>
        implements UserService {

    public UserServiceImpl(UserRepository repository) {
        super(repository);
    }
}
