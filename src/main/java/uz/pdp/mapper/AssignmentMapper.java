package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.entity.Assignment;

@Component
public class AssignmentMapper {

    public Assignment toEntity(Assignment entity) {
        return entity;
    }

    public Assignment toModel(Assignment entity) {
        return entity;
    }
}
