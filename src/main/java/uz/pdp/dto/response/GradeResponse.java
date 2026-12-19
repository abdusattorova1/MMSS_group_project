package uz.pdp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.enums.GradeType;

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

    private GradeType type;

    private Long assignmentId;

    private String assignmentTitle;

    private Long groupId;

    private String groupName;

    /** Imtihon nomi (type=EXAM). */
    private String title;

    private Double score;

    private String feedback;

    private Long teacherId;

    private String teacherName;

    private LocalDateTime gradedAt;
}
