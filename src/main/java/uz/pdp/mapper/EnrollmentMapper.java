package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Enrollment;

@Component
public class EnrollmentMapper {

    public Enrollment toEntity(Enrollment entity) {
        return entity;
    }

    public Enrollment toModel(Enrollment entity) {
        return entity;
    }
}
