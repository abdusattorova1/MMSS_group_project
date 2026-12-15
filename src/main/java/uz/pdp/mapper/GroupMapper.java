package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.entity.Group;

@Component
public class GroupMapper {

    public Group toEntity(Group entity) {
        return entity;
    }

    public Group toModel(Group entity) {
        return entity;
    }
}