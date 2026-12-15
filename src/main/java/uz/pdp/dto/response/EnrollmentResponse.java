package uz.pdp.dto.response;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentResponse {

    private Long id;

    private Long studentId;

    private String studentName;

    private Long groupId;

    private String groupName;

    private LocalDate enrollmentDate;

    private boolean active;
}
