package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.entity.Course;

@Component
public class CourseMapper {

    public Course toEntity(Course entity) {
        return entity;
    }

    public Course toModel(Course entity) {
        return entity;
    }
}
