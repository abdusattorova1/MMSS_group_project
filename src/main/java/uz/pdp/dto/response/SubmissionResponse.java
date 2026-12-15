package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

import uz.pdp.enums.SubmissionStatus;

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

    private String fileUrl;

    private LocalDateTime submittedAt;

    private SubmissionStatus status;
}
