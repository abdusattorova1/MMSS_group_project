package uz.pdp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GroupRequest {

    @NotBlank
    @Size(max = 150)
    private String name;

    @NotNull
    private Long courseId;

    @NotNull
    private Long teacherId;

    @NotNull
    @Positive
    private Integer maxStudents;

    @Size(max = 255)
    private String schedule;
}
