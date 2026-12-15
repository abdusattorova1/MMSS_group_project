package uz.pdp.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank
    private String fullName;

    @NotBlank
    private String username;

    private String phoneNumber;

    private Long roleId;
}
