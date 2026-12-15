package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Material;

@Component
public class MaterialMapper {

    public Material toEntity(Material entity) {
        return entity;
    }

    public Material toModel(Material entity) {
        return entity;
    }
}
