package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.entity.Lesson;

@Component
public class LessonMapper {

    public Lesson toEntity(Lesson entity) {
        return entity;
    }

    public Lesson toModel(Lesson entity) {
        return entity;
    }
}
