package uz.pdp.dto.response;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaterialResponse {

    private Long id;

    private String title;

    private String description;

    private String fileName;

    private String fileUrl;

    private Long groupId;

    private String groupName;

    private Long teacherId;

    private String teacherName;

    private LocalDateTime uploadedAt;
}
