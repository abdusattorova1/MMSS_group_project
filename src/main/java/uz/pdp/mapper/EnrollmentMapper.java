package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.EnrollmentResponse;
import uz.pdp.entity.Enrollment;

@Component
public class EnrollmentMapper {

    public EnrollmentResponse toResponse(Enrollment enrollment) {
        return EnrollmentResponse.builder()
                .id(enrollment.getId())
                .studentId(enrollment.getStudent().getId())
                .studentName(enrollment.getStudent().getFullName())
                .groupId(enrollment.getGroup().getId())
                .groupName(enrollment.getGroup().getName())
                .enrollmentDate(enrollment.getEnrollmentDate())
                .active(enrollment.isActive())
                .build();
    }
}
