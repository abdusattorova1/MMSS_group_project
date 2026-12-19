package uz.pdp.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.enums.GradeType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GradeRequest {

    @NotNull
    private Long studentId;

    /** ASSIGNMENT (standart) yoki EXAM. */
    private GradeType type = GradeType.ASSIGNMENT;

    /** type=ASSIGNMENT bo'lganda majburiy. */
    private Long assignmentId;

    /** type=EXAM bo'lganda majburiy. */
    private Long groupId;

    /** Imtihon nomi (type=EXAM). */
    @Size(max = 150)
    private String title;

    @NotNull
    @DecimalMin("0.0")
    @DecimalMax("100.0")
    private Double score;

    @Size(max = 2000)
    private String feedback;
}
