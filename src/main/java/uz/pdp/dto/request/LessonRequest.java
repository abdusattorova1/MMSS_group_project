package uz.pdp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LessonRequest {

    @NotNull
    private Long groupId;

    @NotBlank
    @Size(max = 200)
    private String topic;

    @NotNull
    private LocalDateTime lessonDate;

    @NotNull
    @Positive
    private Integer durationMinutes;

    @Size(max = 2000)
    private String description;
}
