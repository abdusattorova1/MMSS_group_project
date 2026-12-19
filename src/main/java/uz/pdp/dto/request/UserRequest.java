package uz.pdp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.enums.RoleName;

/** Admin tomonidan foydalanuvchi yaratish / yangilash. */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserRequest {

    @NotBlank
    @Size(max = 150)
    private String fullName;

    @NotBlank
    @Size(min = 4, max = 50)
    @Pattern(regexp = "^[a-zA-Z0-9._-]+$",
            message = "Username may contain only letters, digits, '.', '_' and '-'")
    private String username;

    @Size(max = 30)
    private String phoneNumber;

    /** Yaratishda majburiy; yangilashda berilmasa o'zgarmaydi. */
    @Size(min = 8, max = 100, message = "Password must contain at least 8 characters")
    private String password;

    @NotNull
    private RoleName role;
}
