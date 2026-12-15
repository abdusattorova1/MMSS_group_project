package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentRequest {

    @NotBlank
    private String title;

    private String description;

    @NotNull
    private Long groupId;

    @NotNull
    private Long teacherId;

    @NotNull
    private LocalDateTime deadline;
}