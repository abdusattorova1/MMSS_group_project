package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GradeRequest {

    @NotNull
    private Long studentId;

    @NotNull
    private Long assignmentId;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private Double score;

    private String feedback;

    @NotNull
    private Long teacherId;
}
