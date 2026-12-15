package uz.pdp.dto.response;


import lombok.*;

import uz.pdp.enums.AttendanceStatus;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceResponse {

    private Long id;

    private Long lessonId;

    private String lessonTopic;

    private Long studentId;

    private String studentName;

    private AttendanceStatus status;

    private String comment;
}
