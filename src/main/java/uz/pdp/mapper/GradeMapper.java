package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.GradeResponse;
import uz.pdp.entity.Grade;

@Component
public class GradeMapper {

    public GradeResponse toResponse(Grade grade) {
        return GradeResponse.builder()
                .id(grade.getId())
                .studentId(grade.getStudent().getId())
                .studentName(grade.getStudent().getFullName())
                .type(grade.getType())
                .assignmentId(grade.getAssignment() != null ? grade.getAssignment().getId() : null)
                .assignmentTitle(grade.getAssignment() != null ? grade.getAssignment().getTitle() : null)
                .groupId(grade.getGroup().getId())
                .groupName(grade.getGroup().getName())
                .title(grade.getTitle())
                .score(grade.getScore())
                .feedback(grade.getFeedback())
                .teacherId(grade.getTeacher().getId())
                .teacherName(grade.getTeacher().getFullName())
                .gradedAt(grade.getGradedAt())
                .build();
    }
}
