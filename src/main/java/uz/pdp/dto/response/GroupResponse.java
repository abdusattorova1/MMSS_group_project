package uz.pdp.dto.response;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupResponse {

    private Long id;

    private String name;

    private Long courseId;

    private String courseName;

    private Long teacherId;

    private String teacherName;

    private Integer maxStudents;

    private Integer currentStudents;

    private String schedule;

    private boolean active;
}
