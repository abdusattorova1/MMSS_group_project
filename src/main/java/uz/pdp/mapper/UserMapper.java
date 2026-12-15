package uz.pdp.mapper;


import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.User;

@Component
public class UserMapper {

    public User toEntity(User entity) {
        return entity;
    }

    public User toModel(User entity) {
        return entity;
    }
}
