package uz.pdp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.enums.SubmissionStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubmissionResponse {

    private Long id;

    private Long assignmentId;

    private String assignmentTitle;

    private Long studentId;

    private String studentName;

    private String answer;

    private String fileName;

    /** Fayl bo'lsa yuklab olish endpointi, aks holda null. */
    private String fileUrl;

    private LocalDateTime submittedAt;

    private SubmissionStatus status;
}
