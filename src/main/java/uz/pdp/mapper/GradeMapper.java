package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.entity.Grade;

@Component
public class GradeMapper {

    public Grade toEntity(Grade entity) {
        return entity;
    }

    public Grade toModel(Grade entity) {
        return entity;
    }
}
