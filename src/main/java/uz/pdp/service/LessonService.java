package uz.pdp.service;

import uz.pdp.dto.request.LessonRequest;
import uz.pdp.dto.response.LessonResponse;

import java.util.List;

public interface LessonService {

    LessonResponse createLesson(LessonRequest request);

    LessonResponse getLessonById(Long id);

    List<LessonResponse> getLessonsByGroup(Long groupId);

    LessonResponse updateLesson(Long id, LessonRequest request);

    void deleteLesson(Long id);
}
