package uz.pdp.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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

    /** Yuklab olish endpointi: GET {fileUrl} (Authorization bilan). */
    private String fileUrl;

    private String contentType;

    private Long fileSize;

    private Long groupId;

    private String groupName;

    private Long teacherId;

    private String teacherName;

    private LocalDateTime uploadedAt;
}
