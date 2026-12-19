package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.AttendanceResponse;
import uz.pdp.entity.Attendance;

@Component
public class AttendanceMapper {

    public AttendanceResponse toResponse(Attendance attendance) {
        return AttendanceResponse.builder()
                .id(attendance.getId())
                .lessonId(attendance.getLesson().getId())
                .lessonTopic(attendance.getLesson().getTopic())
                .studentId(attendance.getStudent().getId())
                .studentName(attendance.getStudent().getFullName())
                .status(attendance.getStatus())
                .comment(attendance.getComment())
                .build();
    }
}
