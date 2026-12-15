package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentResponse {

    private Long id;

    private String title;

    private String description;

    private Long groupId;

    private String groupName;

    private Long teacherId;

    private String teacherName;

    private LocalDateTime deadline;

    private LocalDateTime createdAt;
}
