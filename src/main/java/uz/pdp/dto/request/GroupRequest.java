package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GroupRequest {

    @NotBlank
    private String name;

    @NotNull
    private Long courseId;

    @NotNull
    private Long teacherId;

    @NotNull
    @Positive
    private Integer maxStudents;

    private String schedule;
}
