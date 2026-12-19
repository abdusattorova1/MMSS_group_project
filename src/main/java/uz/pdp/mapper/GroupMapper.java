package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.GroupResponse;
import uz.pdp.entity.Group;

@Component
public class GroupMapper {

    public GroupResponse toResponse(Group group, long currentStudents) {
        return GroupResponse.builder()
                .id(group.getId())
                .name(group.getName())
                .courseId(group.getCourse().getId())
                .courseName(group.getCourse().getName())
                .teacherId(group.getTeacher().getId())
                .teacherName(group.getTeacher().getFullName())
                .maxStudents(group.getMaxStudents())
                .currentStudents((int) currentStudents)
                .schedule(group.getSchedule())
                .active(group.isActive())
                .build();
    }
}
