package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.LessonRequest;
import uz.pdp.dto.response.LessonResponse;
import uz.pdp.entity.Group;
import uz.pdp.entity.Lesson;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.LessonMapper;
import uz.pdp.repository.AttendanceRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.LessonRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.LessonService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final GroupRepository groupRepository;
    private final AttendanceRepository attendanceRepository;
    private final LessonMapper lessonMapper;
    private final AccessGuard accessGuard;

    @Override
    public LessonResponse createLesson(LessonRequest request) {
        Group group = findGroup(request.getGroupId());
        accessGuard.requireGroupStaff(group);

        Lesson lesson = Lesson.builder()
                .group(group)
                .topic(request.getTopic().trim())
                .lessonDate(request.getLessonDate())
                .durationMinutes(request.getDurationMinutes())
                .description(request.getDescription())
                .build();

        return lessonMapper.toResponse(lessonRepository.save(lesson));
    }

    @Override
    @Transactional(readOnly = true)
    public LessonResponse getLessonById(Long id) {
        Lesson lesson = findLesson(id);
        accessGuard.requireGroupAccess(lesson.getGroup());
        return lessonMapper.toResponse(lesson);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LessonResponse> getLessonsByGroup(Long groupId) {
        accessGuard.requireGroupAccess(findGroup(groupId));
        return lessonRepository.findByGroupIdOrderByLessonDateAsc(groupId)
                .stream().map(lessonMapper::toResponse).toList();
    }

    @Override
    public LessonResponse updateLesson(Long id, LessonRequest request) {
        Lesson lesson = findLesson(id);
        accessGuard.requireGroupStaff(lesson.getGroup());

        if (!lesson.getGroup().getId().equals(request.getGroupId())) {
            throw new BadRequestException("Lesson's group cannot be changed");
        }

        lesson.setTopic(request.getTopic().trim());
        lesson.setLessonDate(request.getLessonDate());
        lesson.setDurationMinutes(request.getDurationMinutes());
        lesson.setDescription(request.getDescription());

        return lessonMapper.toResponse(lessonRepository.save(lesson));
    }

    @Override
    public void deleteLesson(Long id) {
        Lesson lesson = findLesson(id);
        accessGuard.requireGroupStaff(lesson.getGroup());

        attendanceRepository.deleteByLessonId(id);
        lessonRepository.delete(lesson);
    }

    private Lesson findLesson(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found: " + id));
    }

    private Group findGroup(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));
    }
}
