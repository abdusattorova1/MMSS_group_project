package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaterialRequest {

    @NotBlank
    private String title;

    private String description;

    @NotBlank
    private String fileName;

    @NotBlank
    private String fileUrl;

    @NotNull
    private Long groupId;

    @NotNull
    private Long teacherId;
}
