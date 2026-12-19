package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.AssignmentResponse;
import uz.pdp.entity.Assignment;

@Component
public class AssignmentMapper {

    public AssignmentResponse toResponse(Assignment assignment) {
        return AssignmentResponse.builder()
                .id(assignment.getId())
                .title(assignment.getTitle())
                .description(assignment.getDescription())
                .groupId(assignment.getGroup().getId())
                .groupName(assignment.getGroup().getName())
                .teacherId(assignment.getTeacher().getId())
                .teacherName(assignment.getTeacher().getFullName())
                .deadline(assignment.getDeadline())
                .createdAt(assignment.getCreatedAt())
                .build();
    }
}
