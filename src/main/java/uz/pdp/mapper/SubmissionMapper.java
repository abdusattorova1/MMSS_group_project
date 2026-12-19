package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.response.SubmissionResponse;
import uz.pdp.entity.Submission;

@Component
public class SubmissionMapper {

    public SubmissionResponse toResponse(Submission submission) {
        boolean hasFile = submission.getStoredName() != null;
        return SubmissionResponse.builder()
                .id(submission.getId())
                .assignmentId(submission.getAssignment().getId())
                .assignmentTitle(submission.getAssignment().getTitle())
                .studentId(submission.getStudent().getId())
                .studentName(submission.getStudent().getFullName())
                .answer(submission.getAnswer())
                .fileName(submission.getFileName())
                .fileUrl(hasFile ? "/api/submissions/" + submission.getId() + "/download" : null)
                .submittedAt(submission.getSubmittedAt())
                .status(submission.getStatus())
                .build();
    }
}
