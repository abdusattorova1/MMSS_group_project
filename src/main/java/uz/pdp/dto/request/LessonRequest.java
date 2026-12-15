package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LessonRequest {

    @NotNull
    private Long groupId;

    @NotBlank
    private String topic;

    @NotNull
    @Future
    private LocalDateTime lessonDate;

    @NotNull
    @Positive
    private Integer durationMinutes;

    private String description;
}
