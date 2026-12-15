package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GradeResponse {

    private Long id;

    private Long studentId;

    private String studentName;

    private Long assignmentId;

    private String assignmentTitle;

    private Double score;

    private String feedback;

    private Long teacherId;

    private String teacherName;

    private LocalDateTime gradedAt;
}
