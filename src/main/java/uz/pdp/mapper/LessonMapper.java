package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.LessonResponse;
import uz.pdp.entity.Lesson;

@Component
public class LessonMapper {

    public LessonResponse toResponse(Lesson lesson) {
        return LessonResponse.builder()
                .id(lesson.getId())
                .groupId(lesson.getGroup().getId())
                .groupName(lesson.getGroup().getName())
                .topic(lesson.getTopic())
                .lessonDate(lesson.getLessonDate())
                .durationMinutes(lesson.getDurationMinutes())
                .description(lesson.getDescription())
                .build();
    }
}
