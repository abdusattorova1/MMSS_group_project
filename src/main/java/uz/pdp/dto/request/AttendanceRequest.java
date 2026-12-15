package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

import uz.pdp.enums.AttendanceStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceRequest {

    @NotNull
    private Long lessonId;

    @NotNull
    private Long studentId;

    @NotNull
    private AttendanceStatus status;

    private String comment;
}
