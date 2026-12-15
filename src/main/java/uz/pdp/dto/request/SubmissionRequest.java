package uz.pdp.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionRequest {

    @NotNull
    private Long assignmentId;

    private String answer;

    private String fileUrl;
}