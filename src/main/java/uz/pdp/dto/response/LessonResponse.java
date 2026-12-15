package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LessonResponse {

    private Long id;

    private Long groupId;

    private String groupName;

    private String topic;

    private LocalDateTime lessonDate;

    private Integer durationMinutes;

    private String description;
}
